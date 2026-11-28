package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class HlsMediaChunk extends MediaChunk {
    public static final String PRIV_TIMESTAMP_FRAME_OWNER = "com.apple.streaming.transportStreamTimestamp";
    private static final String TAG = "HlsMediaChunk";
    public final int discontinuitySequenceNumber;
    private final DrmInitData drmInitData;
    public final byte[] encryptionKey;
    public final int encryptionMethodType;
    private Extractor extractor;
    private final HlsExtractorFactory extractorFactory;
    private final boolean hasGapTag;
    private final Id3Decoder id3Decoder;
    private boolean initDataLoadRequired;
    private final DataSource initDataSource;
    private final DataSpec initDataSpec;
    private final boolean initSegmentEncrypted;
    private boolean isExtractorReusable;
    private final boolean isMasterTimestampSource;
    private volatile boolean loadCanceled;
    private boolean loadCompleted;
    private final boolean mediaSegmentEncrypted;
    private final List<Format> muxedCaptionFormats;
    private int nextLoadPosition;
    private HlsSampleStreamWrapper output;
    public final boolean persistentKey;
    public final Uri playlistUrl;
    private final Extractor previousExtractor;
    private final ParsableByteArray scratchId3Data;
    private final boolean shouldSpliceIn;
    private final TimestampAdjuster timestampAdjuster;
    public final int uid;
    private static final PositionHolder DUMMY_POSITION_HOLDER = new PositionHolder();
    private static final AtomicInteger uidSource = new AtomicInteger();

    private HlsMediaChunk(HlsExtractorFactory hlsExtractorFactory, DataSource dataSource, DataSpec dataSpec, Format format, boolean z10, DataSource dataSource2, DataSpec dataSpec2, boolean z11, Uri uri, List<Format> list, int i10, Object obj, long j10, long j11, long j12, int i11, boolean z12, boolean z13, TimestampAdjuster timestampAdjuster, DrmInitData drmInitData, Extractor extractor, Id3Decoder id3Decoder, ParsableByteArray parsableByteArray, boolean z14, byte[] bArr, int i12, boolean z15) {
        super(dataSource, dataSpec, format, i10, obj, j10, j11, j12);
        this.mediaSegmentEncrypted = z10;
        this.discontinuitySequenceNumber = i11;
        this.initDataSpec = dataSpec2;
        this.initDataSource = dataSource2;
        this.initDataLoadRequired = dataSpec2 != null;
        this.initSegmentEncrypted = z11;
        this.playlistUrl = uri;
        this.isMasterTimestampSource = z13;
        this.timestampAdjuster = timestampAdjuster;
        this.hasGapTag = z12;
        this.extractorFactory = hlsExtractorFactory;
        this.muxedCaptionFormats = list;
        this.drmInitData = drmInitData;
        this.previousExtractor = extractor;
        this.id3Decoder = id3Decoder;
        this.scratchId3Data = parsableByteArray;
        this.shouldSpliceIn = z14;
        this.uid = uidSource.getAndIncrement();
        this.encryptionKey = bArr;
        this.encryptionMethodType = i12;
        this.persistentKey = z15;
        long j13 = dataSpec.position;
    }

    private static DataSource buildDataSource(DataSource dataSource, byte[] bArr, byte[] bArr2, int i10) {
        if (bArr == null || i10 != 1) {
            return dataSource;
        }
        Assertions.checkNotNull(bArr2);
        return new Aes128DataSource(dataSource, bArr, bArr2);
    }

    public static HlsMediaChunk createInstance(HlsExtractorFactory hlsExtractorFactory, DataSource dataSource, Format format, long j10, HlsMediaPlaylist hlsMediaPlaylist, int i10, Uri uri, List<Format> list, int i11, Object obj, boolean z10, TimestampAdjusterProvider timestampAdjusterProvider, HlsMediaChunk hlsMediaChunk, byte[] bArr, byte[] bArr2, int i12, boolean z11) {
        DataSource dataSourceBuildDataSource;
        DataSpec dataSpec;
        boolean z12;
        Uri uri2;
        Id3Decoder id3Decoder;
        ParsableByteArray parsableByteArray;
        Extractor extractor;
        boolean z13;
        HlsMediaPlaylist.Segment segment = hlsMediaPlaylist.segments.get(i10);
        DataSpec dataSpec2 = new DataSpec(UriUtil.resolveToUri(hlsMediaPlaylist.baseUri, segment.url), segment.byterangeOffset, segment.byterangeLength, null);
        boolean z14 = bArr != null;
        DataSource dataSourceBuildDataSource2 = buildDataSource(dataSource, bArr, z14 ? getEncryptionIvArray((String) Assertions.checkNotNull(segment.encryptionIV)) : null, i12);
        HlsMediaPlaylist.Segment segment2 = segment.initializationSegment;
        if (segment2 != null) {
            z12 = bArr2 != null;
            dataSpec = new DataSpec(UriUtil.resolveToUri(hlsMediaPlaylist.baseUri, segment2.url), segment2.byterangeOffset, segment2.byterangeLength, null);
            dataSourceBuildDataSource = buildDataSource(dataSource, bArr2, null, i12);
        } else {
            dataSourceBuildDataSource = null;
            dataSpec = null;
            z12 = false;
        }
        long j11 = j10 + segment.relativeStartTimeUs;
        long j12 = segment.durationUs + j11;
        int i13 = hlsMediaPlaylist.discontinuitySequence + segment.relativeDiscontinuitySequence;
        if (hlsMediaChunk == null || (id3Decoder = hlsMediaChunk.id3Decoder) == null) {
            uri2 = uri;
            id3Decoder = new Id3Decoder();
            parsableByteArray = new ParsableByteArray(10);
            extractor = null;
            z13 = false;
        } else {
            ParsableByteArray parsableByteArray2 = hlsMediaChunk.scratchId3Data;
            uri2 = uri;
            boolean z15 = (uri2.equals(hlsMediaChunk.playlistUrl) && hlsMediaChunk.loadCompleted) ? false : true;
            extractor = (hlsMediaChunk.isExtractorReusable && hlsMediaChunk.discontinuitySequenceNumber == i13 && !z15) ? hlsMediaChunk.extractor : null;
            z13 = z15;
            parsableByteArray = parsableByteArray2;
        }
        return new HlsMediaChunk(hlsExtractorFactory, dataSourceBuildDataSource2, dataSpec2, format, z14, dataSourceBuildDataSource, dataSpec, z12, uri2, list, i11, obj, j11, j12, hlsMediaPlaylist.mediaSequence + ((long) i10), i13, segment.hasGapTag, z10, timestampAdjusterProvider.getAdjuster(i13), segment.drmInitData, extractor, id3Decoder, parsableByteArray, z13, bArr, i12, z11);
    }

    private void feedDataToExtractor(DataSource dataSource, DataSpec dataSpec, boolean z10) throws InterruptedException, IOException {
        DataSpec dataSpecSubrange;
        boolean z11;
        int i10 = 0;
        if (z10) {
            z11 = this.nextLoadPosition != 0;
            dataSpecSubrange = dataSpec;
        } else {
            dataSpecSubrange = dataSpec.subrange(this.nextLoadPosition);
            z11 = false;
        }
        try {
            DefaultExtractorInput defaultExtractorInputPrepareExtraction = prepareExtraction(dataSource, dataSpecSubrange);
            if (z11) {
                defaultExtractorInputPrepareExtraction.skipFully(this.nextLoadPosition);
            }
            while (i10 == 0) {
                try {
                    if (this.loadCanceled) {
                        break;
                    } else {
                        i10 = this.extractor.read(defaultExtractorInputPrepareExtraction, DUMMY_POSITION_HOLDER);
                    }
                } catch (Throwable th2) {
                    this.nextLoadPosition = (int) (defaultExtractorInputPrepareExtraction.getPosition() - dataSpec.absoluteStreamPosition);
                    throw th2;
                }
            }
            this.nextLoadPosition = (int) (defaultExtractorInputPrepareExtraction.getPosition() - dataSpec.absoluteStreamPosition);
            Util.closeQuietly(dataSource);
        } catch (Throwable th3) {
            Util.closeQuietly(dataSource);
            throw th3;
        }
    }

    private static byte[] getEncryptionIvArray(String str) {
        if (Util.toLowerInvariant(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    private void loadMedia() throws InterruptedException, IOException {
        if (!this.isMasterTimestampSource) {
            this.timestampAdjuster.waitUntilInitialized();
        } else if (this.timestampAdjuster.getFirstSampleTimestampUs() == Long.MAX_VALUE) {
            this.timestampAdjuster.setFirstSampleTimestampUs(this.startTimeUs);
        }
        feedDataToExtractor(this.dataSource, this.dataSpec, this.mediaSegmentEncrypted);
    }

    private void maybeLoadInitData() throws InterruptedException, IOException {
        if (this.initDataLoadRequired) {
            Assertions.checkNotNull(this.initDataSource);
            Assertions.checkNotNull(this.initDataSpec);
            feedDataToExtractor(this.initDataSource, this.initDataSpec, this.initSegmentEncrypted);
            this.nextLoadPosition = 0;
            this.initDataLoadRequired = false;
        }
    }

    private long peekId3PrivTimestamp(ExtractorInput extractorInput) throws Throwable {
        byte[] bArr;
        extractorInput.resetPeekPosition();
        ParsableByteArray parsableByteArray = this.scratchId3Data;
        if (parsableByteArray != null && (bArr = parsableByteArray.data) != null) {
            try {
                extractorInput.peekFully(bArr, 0, 10);
                this.scratchId3Data.reset(10);
                if (this.scratchId3Data.readUnsignedInt24() != 4801587) {
                    return C16311C.TIME_UNSET;
                }
                this.scratchId3Data.skipBytes(3);
                int synchSafeInt = this.scratchId3Data.readSynchSafeInt();
                int i10 = synchSafeInt + 10;
                if (i10 > this.scratchId3Data.capacity()) {
                    ParsableByteArray parsableByteArray2 = this.scratchId3Data;
                    byte[] bArr2 = parsableByteArray2.data;
                    parsableByteArray2.reset(i10);
                    System.arraycopy(bArr2, 0, this.scratchId3Data.data, 0, 10);
                }
                extractorInput.peekFully(this.scratchId3Data.data, 10, synchSafeInt);
                Metadata metadataDecode = this.id3Decoder.decode(this.scratchId3Data.data, synchSafeInt);
                if (metadataDecode == null) {
                    return C16311C.TIME_UNSET;
                }
                int length = metadataDecode.length();
                for (int i11 = 0; i11 < length; i11++) {
                    Metadata.Entry entry = metadataDecode.get(i11);
                    if (entry instanceof PrivFrame) {
                        PrivFrame privFrame = (PrivFrame) entry;
                        if (PRIV_TIMESTAMP_FRAME_OWNER.equals(privFrame.owner)) {
                            System.arraycopy(privFrame.privateData, 0, this.scratchId3Data.data, 0, 8);
                            this.scratchId3Data.reset(8);
                            return this.scratchId3Data.readLong() & 8589934591L;
                        }
                    }
                }
            } catch (EOFException unused) {
            }
        }
        return C16311C.TIME_UNSET;
    }

    private DefaultExtractorInput prepareExtraction(DataSource dataSource, DataSpec dataSpec) throws Throwable {
        Uri uri;
        long jOpen = dataSource.open(dataSpec);
        long jMax = Math.max((int) (TimeUnit.MILLISECONDS.convert(this.endTimeUs - this.startTimeUs, TimeUnit.MICROSECONDS) * 0.8d), 1000L);
        if (dataSpec != null && (uri = dataSpec.uri) != null) {
            uri.getLastPathSegment();
        }
        long j10 = dataSpec.position;
        dataSource.setDownloadDeadlineInMs(jMax);
        DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(dataSource, dataSpec.absoluteStreamPosition, jOpen);
        if (this.extractor == null) {
            long jPeekId3PrivTimestamp = peekId3PrivTimestamp(defaultExtractorInput);
            defaultExtractorInput.resetPeekPosition();
            HlsExtractorFactory.Result resultCreateExtractor = this.extractorFactory.createExtractor(this.previousExtractor, dataSpec.uri, this.trackFormat, this.muxedCaptionFormats, this.timestampAdjuster, dataSource.getResponseHeaders(), defaultExtractorInput);
            this.extractor = resultCreateExtractor.extractor;
            this.isExtractorReusable = resultCreateExtractor.isReusable;
            if (resultCreateExtractor.isPackedAudioExtractor) {
                this.output.setSampleOffsetUs(jPeekId3PrivTimestamp != C16311C.TIME_UNSET ? this.timestampAdjuster.adjustTsTimestamp(jPeekId3PrivTimestamp) : this.startTimeUs);
            } else {
                this.output.setSampleOffsetUs(0L);
            }
            this.output.onNewExtractor();
            this.extractor.init(this.output);
        }
        this.output.setDrmInitData(this.drmInitData);
        return defaultExtractorInput;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void cancelLoad() {
        DataSpec dataSpec = this.initDataSpec;
        (dataSpec == null ? "null" : Long.valueOf(dataSpec.position)).toString();
        DataSpec dataSpec2 = this.initDataSpec;
        (dataSpec2 != null ? Long.valueOf(dataSpec2.length) : "null").toString();
        this.loadCanceled = true;
    }

    public void init(HlsSampleStreamWrapper hlsSampleStreamWrapper) {
        this.output = hlsSampleStreamWrapper;
        hlsSampleStreamWrapper.init(this.uid, this.shouldSpliceIn);
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    public boolean isLoadCompleted() {
        return this.loadCompleted;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    public void load() throws InterruptedException, IOException {
        Extractor extractor;
        DataSpec dataSpec = this.initDataSpec;
        (dataSpec == null ? "null" : Long.valueOf(dataSpec.position)).toString();
        DataSpec dataSpec2 = this.initDataSpec;
        (dataSpec2 != null ? Long.valueOf(dataSpec2.length) : "null").toString();
        Assertions.checkNotNull(this.output);
        if (this.extractor == null && (extractor = this.previousExtractor) != null) {
            this.extractor = extractor;
            this.isExtractorReusable = true;
            this.initDataLoadRequired = false;
        }
        maybeLoadInitData();
        if (this.loadCanceled) {
            return;
        }
        if (!this.hasGapTag) {
            loadMedia();
        }
        this.loadCompleted = true;
    }

    public long segmentDurationMs() {
        return TimeUnit.MILLISECONDS.convert(this.endTimeUs - this.startTimeUs, TimeUnit.MICROSECONDS);
    }
}

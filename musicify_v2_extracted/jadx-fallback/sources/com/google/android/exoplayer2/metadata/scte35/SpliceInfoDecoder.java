package com.google.android.exoplayer2.metadata.scte35;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SpliceInfoDecoder implements com.google.android.exoplayer2.metadata.MetadataDecoder {
    private static final int TYPE_PRIVATE_COMMAND = 255;
    private static final int TYPE_SPLICE_INSERT = 5;
    private static final int TYPE_SPLICE_NULL = 0;
    private static final int TYPE_SPLICE_SCHEDULE = 4;
    private static final int TYPE_TIME_SIGNAL = 6;
    private final com.google.android.exoplayer2.util.ParsableByteArray sectionData;
    private final com.google.android.exoplayer2.util.ParsableBitArray sectionHeader;
    private com.google.android.exoplayer2.util.TimestampAdjuster timestampAdjuster;

    public SpliceInfoDecoder() {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>()
            r1.sectionData = r0
            com.google.android.exoplayer2.util.ParsableBitArray r0 = new com.google.android.exoplayer2.util.ParsableBitArray
            r0.<init>()
            r1.sectionHeader = r0
            return
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataDecoder
    public com.google.android.exoplayer2.metadata.Metadata decode(com.google.android.exoplayer2.metadata.MetadataInputBuffer r9) {
            r8 = this;
            r0 = 0
            r1 = 1
            java.nio.ByteBuffer r2 = r9.data
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            com.google.android.exoplayer2.util.TimestampAdjuster r3 = r8.timestampAdjuster
            if (r3 == 0) goto L18
            long r4 = r9.subsampleOffsetUs
            long r6 = r3.getTimestampOffsetUs()
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 == 0) goto L29
        L18:
            com.google.android.exoplayer2.util.TimestampAdjuster r3 = new com.google.android.exoplayer2.util.TimestampAdjuster
            long r4 = r9.timeUs
            r3.<init>(r4)
            r8.timestampAdjuster = r3
            long r4 = r9.timeUs
            long r6 = r9.subsampleOffsetUs
            long r4 = r4 - r6
            r3.adjustSampleTimestamp(r4)
        L29:
            byte[] r9 = r2.array()
            int r2 = r2.limit()
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r8.sectionData
            r3.reset(r9, r2)
            com.google.android.exoplayer2.util.ParsableBitArray r3 = r8.sectionHeader
            r3.reset(r9, r2)
            com.google.android.exoplayer2.util.ParsableBitArray r9 = r8.sectionHeader
            r2 = 39
            r9.skipBits(r2)
            com.google.android.exoplayer2.util.ParsableBitArray r9 = r8.sectionHeader
            int r9 = r9.readBits(r1)
            long r2 = (long) r9
            r9 = 32
            long r2 = r2 << r9
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r8.sectionHeader
            int r9 = r4.readBits(r9)
            long r4 = (long) r9
            long r2 = r2 | r4
            com.google.android.exoplayer2.util.ParsableBitArray r9 = r8.sectionHeader
            r4 = 20
            r9.skipBits(r4)
            com.google.android.exoplayer2.util.ParsableBitArray r9 = r8.sectionHeader
            r4 = 12
            int r9 = r9.readBits(r4)
            com.google.android.exoplayer2.util.ParsableBitArray r4 = r8.sectionHeader
            r5 = 8
            int r4 = r4.readBits(r5)
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r8.sectionData
            r6 = 14
            r5.skipBytes(r6)
            if (r4 == 0) goto La3
            r5 = 255(0xff, float:3.57E-43)
            if (r4 == r5) goto L9c
            r9 = 4
            if (r4 == r9) goto L95
            r9 = 5
            if (r4 == r9) goto L8c
            r9 = 6
            if (r4 == r9) goto L83
            r8 = 0
            goto La8
        L83:
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r8.sectionData
            com.google.android.exoplayer2.util.TimestampAdjuster r8 = r8.timestampAdjuster
            com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand r8 = com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand.parseFromSection(r9, r2, r8)
            goto La8
        L8c:
            com.google.android.exoplayer2.util.ParsableByteArray r9 = r8.sectionData
            com.google.android.exoplayer2.util.TimestampAdjuster r8 = r8.timestampAdjuster
            com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand r8 = com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand.parseFromSection(r9, r2, r8)
            goto La8
        L95:
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r8.sectionData
            com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand r8 = com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand.parseFromSection(r8)
            goto La8
        L9c:
            com.google.android.exoplayer2.util.ParsableByteArray r8 = r8.sectionData
            com.google.android.exoplayer2.metadata.scte35.PrivateCommand r8 = com.google.android.exoplayer2.metadata.scte35.PrivateCommand.parseFromSection(r8, r9, r2)
            goto La8
        La3:
            com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand r8 = new com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand
            r8.<init>()
        La8:
            if (r8 != 0) goto Lb2
            com.google.android.exoplayer2.metadata.Metadata r8 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r9 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r0]
            r8.<init>(r9)
            return r8
        Lb2:
            com.google.android.exoplayer2.metadata.Metadata r9 = new com.google.android.exoplayer2.metadata.Metadata
            com.google.android.exoplayer2.metadata.Metadata$Entry[] r1 = new com.google.android.exoplayer2.metadata.Metadata.Entry[r1]
            r1[r0] = r8
            r9.<init>(r1)
            return r9
    }
}

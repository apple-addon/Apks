package com.apple.android.music.playback.util;

import com.apple.android.music.playback.foothill.FootHillContextProviderImpl;
import com.apple.android.music.renderer.javanative.SVDecryptor;
import com.apple.android.music.renderer.javanative.SVDecryptorFactory;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.mp4.AtomParsers;
import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.extractor.mp4.TrackSampleTable;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.bytedeco.javacpp.IntPointer;
import p195J3.C2533x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PurchaseAssetFileProcessor {
    private static final int STATE_COMPLETE = 4;
    private static final int STATE_READ_ATOM = 2;
    private static final int STATE_READ_HEADER = 1;
    private final File assetFile;
    private ParsableByteArray atomHeader;
    private long atomSize;
    private int atomType;
    private int currentState;
    private Map<Integer, byte[]> dpInfos;
    private int headerBytesRead = 0;
    private RandomAccessFile input;
    private long moovEndPos;
    private Atom.LeafAtom mvhdAtom;
    private Map<Integer, byte[]> pinfs;
    private int trackId;
    private List<Atom.ContainerAtom> trakAtoms;

    public PurchaseAssetFileProcessor(File file) {
        this.assetFile = file;
    }

    private void addAtomToCurrentTrak(Atom atom, int... iArr) throws ParserException {
        if (this.trakAtoms.isEmpty()) {
            throw new ParserException("No valid trak atoms");
        }
        Atom.ContainerAtom containerAtomOfType = (Atom.ContainerAtom) C2533x.m4042b(1, this.trakAtoms);
        for (int i10 : iArr) {
            containerAtomOfType = containerAtomOfType.getContainerAtomOfType(i10);
            if (containerAtomOfType == null) {
                throw new ParserException("Invalid atom structure");
            }
        }
        if (atom instanceof Atom.LeafAtom) {
            containerAtomOfType.add((Atom.LeafAtom) atom);
        } else if (atom instanceof Atom.ContainerAtom) {
            containerAtomOfType.add((Atom.ContainerAtom) atom);
        }
    }

    private static int convertDrmAtom(int i10) {
        if (i10 == 1685220723) {
            return Atom.TYPE_mp4a;
        }
        if (i10 == 1685220713) {
            return Atom.TYPE_avc1;
        }
        if (i10 == 1685220724) {
            return Atom.TYPE_tx3g;
        }
        return i10 == 1882599480 ? Atom.TYPE_c608 : i10;
    }

    private static int convertTrackType(int i10) {
        if (i10 != 2) {
            return i10 != 3 ? 0 : 2;
        }
        return 1;
    }

    private static boolean isSampleTableAtom(int i10) {
        return i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937007471 || i10 == 1937013298 || i10 == 1668232756 || i10 == 1937011571 || i10 == 1668576371;
    }

    private static int parseTkHdAtom(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(Atom.parseFullAtomVersion(parsableByteArray.readInt()) != 0 ? 16 : 8);
        return parsableByteArray.readInt();
    }

    private void processDrmAtom(int i10, int i11, long j10, int i12) throws IOException {
        byte[] bArr;
        ParsableByteArray parsableByteArray = new ParsableByteArray(8);
        long j11 = j10 + ((long) i11);
        long j12 = j10 + ((long) i12);
        long j13 = -1;
        int i13 = 0;
        int i14 = 0;
        while (j12 < j11) {
            this.input.seek(j12);
            parsableByteArray.setPosition(0);
            this.input.readFully(parsableByteArray.data, 0, 8);
            int i15 = parsableByteArray.readInt();
            int i16 = parsableByteArray.readInt();
            if (i16 == 1936289382) {
                j13 = j12;
                i13 = i15;
            } else if (i16 == Mp4Util.ATOM_TYPE_FREE && i14 == 1936289382) {
                i13 += i15;
            }
            j12 += (long) i15;
            i14 = i16;
        }
        if (j13 > j10 && (bArr = this.pinfs.get(Integer.valueOf(this.trackId))) != null && bArr.length <= i13) {
            this.input.seek(j13);
            this.input.write(bArr);
            if (bArr.length < i13) {
                this.input.writeInt(i13 - bArr.length);
                this.input.writeInt(Mp4Util.ATOM_TYPE_FREE);
            }
            this.input.seek(j10 + 4);
            this.input.writeInt(convertDrmAtom(i10));
        }
    }

    private void processStSdAtom() throws IOException {
        PurchaseAssetFileProcessor purchaseAssetFileProcessor;
        if (this.pinfs.containsKey(Integer.valueOf(this.trackId))) {
            ParsableByteArray parsableByteArray = new ParsableByteArray(8);
            this.input.readFully(parsableByteArray.data, 0, 8);
            parsableByteArray.skipBytes(4);
            int i10 = parsableByteArray.readInt();
            int i11 = 0;
            while (i11 < i10) {
                parsableByteArray.setPosition(0);
                this.input.readFully(parsableByteArray.data, 0, 8);
                int i12 = parsableByteArray.readInt();
                int i13 = parsableByteArray.readInt();
                long filePointer = this.input.getFilePointer() - 8;
                if (!Mp4Util.isDrmAtom(i13)) {
                    purchaseAssetFileProcessor = this;
                } else if (i13 == 1685220723) {
                    purchaseAssetFileProcessor = this;
                    purchaseAssetFileProcessor.processDrmAtom(i13, i12, filePointer, 36);
                } else {
                    purchaseAssetFileProcessor = this;
                    if (i13 == 1685220713) {
                        purchaseAssetFileProcessor.processDrmAtom(i13, i12, filePointer, 86);
                    } else if (i13 == 1685220724) {
                        purchaseAssetFileProcessor.processDrmAtom(i13, i12, filePointer, 46);
                    } else if (i13 == 1882599480) {
                        purchaseAssetFileProcessor.processDrmAtom(i13, i12, filePointer, 16);
                    }
                }
                purchaseAssetFileProcessor.input.seek(filePointer + ((long) i12));
                i11++;
                this = purchaseAssetFileProcessor;
            }
        }
    }

    private void processTracks() throws IOException {
        byte[] bArr;
        FileChannel channel = this.input.getChannel();
        for (Atom.ContainerAtom containerAtom : this.trakAtoms) {
            Track trak = AtomParsers.parseTrak(containerAtom, this.mvhdAtom, 0L, null, true, true);
            if (trak != null && (bArr = this.dpInfos.get(Integer.valueOf(trak.f53933id))) != null) {
                SVDecryptor.SVDecryptorPtr sVDecryptorPtrCreate = SVDecryptorFactory.create(2, bArr, bArr.length, null, 0, convertTrackType(trak.type), false, false, new FootHillContextProviderImpl().contextIdentitifer());
                IntPointer intPointer = new IntPointer(1L);
                intPointer.put(0);
                TrackSampleTable stbl = AtomParsers.parseStbl(trak, containerAtom.getContainerAtomOfType(Atom.TYPE_mdia).getContainerAtomOfType(Atom.TYPE_minf).getContainerAtomOfType(Atom.TYPE_stbl), null);
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(stbl.maximumSize);
                for (int i10 = 0; i10 < stbl.sampleCount; i10++) {
                    this.input.seek(stbl.offsets[i10]);
                    byteBufferAllocateDirect.position(0).limit(stbl.sizes[i10]);
                    channel.read(byteBufferAllocateDirect);
                    if (sVDecryptorPtrCreate != null && byteBufferAllocateDirect.position() > 0) {
                        int iPosition = byteBufferAllocateDirect.position();
                        byteBufferAllocateDirect.position(0);
                        sVDecryptorPtrCreate.get().decryptSample(byteBufferAllocateDirect, iPosition, intPointer);
                        int i11 = intPointer.get();
                        if (i11 > iPosition || i11 <= 0) {
                            byteBufferAllocateDirect.position(iPosition);
                        } else {
                            byteBufferAllocateDirect.position(i11);
                        }
                        intPointer.put(0);
                    }
                    this.input.seek(stbl.offsets[i10]);
                    byteBufferAllocateDirect.position(0);
                    channel.write(byteBufferAllocateDirect);
                }
                if (sVDecryptorPtrCreate != null) {
                    sVDecryptorPtrCreate.deallocate();
                }
            }
        }
    }

    private void readAtom() throws IOException {
        long filePointer = this.input.getFilePointer() + (this.atomSize - ((long) this.headerBytesRead));
        int i10 = this.atomType;
        if (i10 == 1836019574) {
            this.moovEndPos = filePointer;
        } else if (i10 == 1836476516) {
            this.mvhdAtom = new Atom.LeafAtom(i10, readAtomData());
        } else if (i10 == 1953653099) {
            this.trakAtoms.add(new Atom.ContainerAtom(i10, filePointer));
        } else if (i10 == 1953196132) {
            ParsableByteArray atomData = readAtomData();
            this.trackId = parseTkHdAtom(atomData);
            addAtomToCurrentTrak(new Atom.LeafAtom(this.atomType, atomData), new int[0]);
        } else if (i10 == 1835297121) {
            addAtomToCurrentTrak(new Atom.ContainerAtom(i10, filePointer), new int[0]);
        } else if (i10 == 1835296868 || i10 == 1751411826) {
            addAtomToCurrentTrak(new Atom.LeafAtom(i10, readAtomData()), Atom.TYPE_mdia);
        } else if (i10 == 1835626086) {
            addAtomToCurrentTrak(new Atom.ContainerAtom(i10, filePointer), Atom.TYPE_mdia);
        } else if (i10 == 1937007212) {
            addAtomToCurrentTrak(new Atom.ContainerAtom(i10, filePointer), Atom.TYPE_mdia, Atom.TYPE_minf);
        } else if (i10 == 1937011556) {
            long filePointer2 = this.input.getFilePointer();
            processStSdAtom();
            this.input.seek(filePointer2);
            addAtomToCurrentTrak(new Atom.LeafAtom(this.atomType, readAtomData()), Atom.TYPE_mdia, Atom.TYPE_minf, Atom.TYPE_stbl);
        } else if (isSampleTableAtom(i10)) {
            addAtomToCurrentTrak(new Atom.LeafAtom(this.atomType, readAtomData()), Atom.TYPE_mdia, Atom.TYPE_minf, Atom.TYPE_stbl);
        } else {
            this.input.seek(filePointer);
        }
        this.headerBytesRead = 0;
        this.currentState = 1;
    }

    private ParsableByteArray readAtomData() throws IOException {
        ParsableByteArray parsableByteArray = new ParsableByteArray((int) this.atomSize);
        System.arraycopy(this.atomHeader.data, 0, parsableByteArray.data, 0, 8);
        this.input.readFully(parsableByteArray.data, 8, ((int) this.atomSize) - 8);
        return parsableByteArray;
    }

    private void readAtomHeader() throws IOException {
        long filePointer = this.input.getFilePointer();
        long j10 = this.moovEndPos;
        if (j10 > 0 && filePointer >= j10) {
            this.currentState = 4;
            return;
        }
        this.input.readFully(this.atomHeader.data, 0, 8);
        if (this.headerBytesRead == 0) {
            this.headerBytesRead = 8;
            this.atomHeader.setPosition(0);
            this.atomSize = this.atomHeader.readUnsignedInt();
            this.atomType = this.atomHeader.readInt();
        }
        long j11 = this.atomSize;
        if (j11 == 1) {
            this.input.readFully(this.atomHeader.data, 8, 8);
            this.headerBytesRead += 8;
            this.atomSize = this.atomHeader.readUnsignedLongToLong();
        } else if (j11 == 0) {
            this.atomSize = (this.input.length() - this.input.getFilePointer()) + ((long) this.headerBytesRead);
        }
        if (this.atomSize < this.headerBytesRead) {
            throw new ParserException("Invalid atom size");
        }
        if (shouldProcessAtom(this.atomType)) {
            this.currentState = 2;
            return;
        }
        this.input.seek(filePointer + this.atomSize);
        this.headerBytesRead = 0;
        this.currentState = 1;
    }

    private static boolean shouldProcessAtom(int i10) {
        return i10 == 1836019574 || i10 == 1836476516 || i10 == 1953653099 || i10 == 1953196132 || i10 == 1835297121 || i10 == 1835296868 || i10 == 1751411826 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1937011571 || i10 == 1668576371;
    }

    public void processAsset(Map<Integer, byte[]> map, Map<Integer, byte[]> map2) throws IOException {
        if (this.assetFile.exists() && this.assetFile.canWrite() && Mp4Util.isMp4(this.assetFile) && map != null && !map.isEmpty()) {
            this.dpInfos = map;
            this.pinfs = map2;
            this.atomHeader = new ParsableByteArray(16);
            this.mvhdAtom = null;
            this.trakAtoms = new ArrayList();
            this.moovEndPos = 0L;
            this.atomType = 0;
            this.atomSize = 0L;
            try {
                this.input = new RandomAccessFile(this.assetFile, "rw");
                this.currentState = 1;
                while (true) {
                    int i10 = this.currentState;
                    if (i10 == 4) {
                        break;
                    }
                    if (i10 == 1) {
                        readAtomHeader();
                    } else if (i10 == 2) {
                        readAtom();
                    }
                }
                processTracks();
            } finally {
                RandomAccessFile randomAccessFile = this.input;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }
}

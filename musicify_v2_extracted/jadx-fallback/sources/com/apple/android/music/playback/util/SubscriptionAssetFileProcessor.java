package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class SubscriptionAssetFileProcessor {
    private static final int STATE_COMPLETE = 3;
    private static final int STATE_READ_ATOM = 2;
    private static final int STATE_READ_HEADER = 1;
    private final java.io.File assetFile;
    private com.google.android.exoplayer2.util.ParsableByteArray atomHeader;
    private long atomSize;
    private int atomType;
    private int currentState;
    private int headerBytesRead;
    private java.io.RandomAccessFile input;
    private long moovEndPos;
    private java.util.Map<java.lang.Integer, byte[]> sinfs1;
    private java.util.Map<java.lang.Integer, byte[]> sinfs2;
    private int trackId;

    public SubscriptionAssetFileProcessor(java.io.File r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.headerBytesRead = r0
            r1.assetFile = r2
            return
    }

    private static int parseTkHdAtom(java.io.RandomAccessFile r3, int r4) throws java.io.IOException {
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>(r4)
            byte[] r1 = r0.data
            r2 = 0
            r3.readFully(r1, r2, r4)
            int r3 = r0.readInt()
            int r3 = com.google.android.exoplayer2.extractor.mp4.Atom.parseFullAtomVersion(r3)
            if (r3 != 0) goto L18
            r3 = 8
            goto L1a
        L18:
            r3 = 16
        L1a:
            r0.skipBytes(r3)
            int r3 = r0.readInt()
            return r3
    }

    private void processDrmAtom(int r17, long r18, int r20) throws java.io.IOException {
            r16 = this;
            r0 = r16
            com.google.android.exoplayer2.util.ParsableByteArray r1 = new com.google.android.exoplayer2.util.ParsableByteArray
            r2 = 8
            r1.<init>(r2)
            r3 = r17
            long r3 = (long) r3
            long r3 = r18 + r3
            r5 = r20
            long r5 = (long) r5
            long r5 = r18 + r5
            r7 = -1
            r9 = 0
            r10 = r9
            r11 = r10
        L18:
            int r12 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r12 >= 0) goto L46
            java.io.RandomAccessFile r12 = r0.input
            r12.seek(r5)
            r1.setPosition(r9)
            java.io.RandomAccessFile r12 = r0.input
            byte[] r13 = r1.data
            r12.readFully(r13, r9, r2)
            int r12 = r1.readInt()
            int r13 = r1.readInt()
            r14 = 1936289382(0x73696e66, float:1.8494329E31)
            if (r13 != r14) goto L3b
            r7 = r5
            r11 = r12
            goto L42
        L3b:
            int r15 = com.apple.android.music.playback.util.Mp4Util.ATOM_TYPE_FREE
            if (r13 != r15) goto L42
            if (r10 != r14) goto L42
            int r11 = r11 + r12
        L42:
            long r14 = (long) r12
            long r5 = r5 + r14
            r10 = r13
            goto L18
        L46:
            int r1 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
            if (r1 > 0) goto L4b
            goto L96
        L4b:
            java.util.Map<java.lang.Integer, byte[]> r1 = r0.sinfs1
            int r2 = r0.trackId
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r1 = r1.get(r2)
            byte[] r1 = (byte[]) r1
            java.util.Map<java.lang.Integer, byte[]> r2 = r0.sinfs2
            if (r2 == 0) goto L6a
            int r3 = r0.trackId
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            byte[] r2 = (byte[]) r2
            goto L6b
        L6a:
            r2 = 0
        L6b:
            if (r1 != 0) goto L6e
            goto L96
        L6e:
            int r3 = r1.length
            if (r2 == 0) goto L72
            int r9 = r2.length
        L72:
            int r3 = r3 + r9
            if (r3 <= r11) goto L76
            goto L96
        L76:
            java.io.RandomAccessFile r4 = r0.input
            r4.seek(r7)
            java.io.RandomAccessFile r4 = r0.input
            r4.write(r1)
            if (r2 == 0) goto L87
            java.io.RandomAccessFile r1 = r0.input
            r1.write(r2)
        L87:
            if (r3 >= r11) goto L96
            java.io.RandomAccessFile r1 = r0.input
            int r11 = r11 - r3
            r1.writeInt(r11)
            java.io.RandomAccessFile r0 = r0.input
            int r1 = com.apple.android.music.playback.util.Mp4Util.ATOM_TYPE_FREE
            r0.writeInt(r1)
        L96:
            return
    }

    private void processStsdAtom(int r14) throws java.io.IOException {
            r13 = this;
            java.io.RandomAccessFile r0 = r13.input
            long r0 = r0.getFilePointer()
            java.util.Map<java.lang.Integer, byte[]> r2 = r13.sinfs1
            int r3 = r13.trackId
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r2 = r2.containsKey(r3)
            if (r2 != 0) goto L1c
            java.io.RandomAccessFile r13 = r13.input
            long r2 = (long) r14
            long r0 = r0 + r2
            r13.seek(r0)
            return
        L1c:
            com.google.android.exoplayer2.util.ParsableByteArray r2 = new com.google.android.exoplayer2.util.ParsableByteArray
            r3 = 8
            r2.<init>(r3)
            java.io.RandomAccessFile r4 = r13.input
            byte[] r5 = r2.data
            r6 = 0
            r4.readFully(r5, r6, r3)
            r4 = 4
            r2.skipBytes(r4)
            int r4 = r2.readInt()
            r5 = r6
        L34:
            if (r5 >= r4) goto L8c
            r2.setPosition(r6)
            java.io.RandomAccessFile r7 = r13.input
            byte[] r8 = r2.data
            r7.readFully(r8, r6, r3)
            int r7 = r2.readInt()
            int r8 = r2.readInt()
            java.io.RandomAccessFile r9 = r13.input
            long r9 = r9.getFilePointer()
            r11 = 8
            long r9 = r9 - r11
            boolean r11 = com.apple.android.music.playback.util.Mp4Util.isDrmAtom(r8)
            if (r11 == 0) goto L82
            r11 = 1685220723(0x64726d73, float:1.7887995E22)
            if (r8 != r11) goto L62
            r8 = 36
            r13.processDrmAtom(r7, r9, r8)
            goto L82
        L62:
            r11 = 1685220713(0x64726d69, float:1.7887984E22)
            if (r8 != r11) goto L6d
            r8 = 86
            r13.processDrmAtom(r7, r9, r8)
            goto L82
        L6d:
            r11 = 1685220724(0x64726d74, float:1.7887996E22)
            if (r8 != r11) goto L78
            r8 = 46
            r13.processDrmAtom(r7, r9, r8)
            goto L82
        L78:
            r11 = 1882599480(0x70363038, float:2.2553826E29)
            if (r8 != r11) goto L82
            r8 = 16
            r13.processDrmAtom(r7, r9, r8)
        L82:
            java.io.RandomAccessFile r8 = r13.input
            long r11 = (long) r7
            long r9 = r9 + r11
            r8.seek(r9)
            int r5 = r5 + 1
            goto L34
        L8c:
            java.io.RandomAccessFile r13 = r13.input
            long r2 = (long) r14
            long r0 = r0 + r2
            r13.seek(r0)
            return
    }

    private void readAtom() throws java.io.IOException {
            r6 = this;
            long r0 = r6.atomSize
            int r2 = r6.headerBytesRead
            long r2 = (long) r2
            long r0 = r0 - r2
            java.io.RandomAccessFile r2 = r6.input
            long r2 = r2.getFilePointer()
            long r2 = r2 + r0
            int r4 = r6.atomType
            r5 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r4 != r5) goto L17
            r6.moovEndPos = r2
            goto L38
        L17:
            r2 = 1953653099(0x7472616b, float:7.681346E31)
            if (r4 != r2) goto L20
            r0 = -1
            r6.trackId = r0
            goto L38
        L20:
            r2 = 1953196132(0x746b6864, float:7.46037E31)
            if (r4 != r2) goto L2f
            java.io.RandomAccessFile r2 = r6.input
            int r0 = (int) r0
            int r0 = parseTkHdAtom(r2, r0)
            r6.trackId = r0
            goto L38
        L2f:
            r2 = 1937011556(0x73747364, float:1.9367383E31)
            if (r4 != r2) goto L38
            int r0 = (int) r0
            r6.processStsdAtom(r0)
        L38:
            r0 = 0
            r6.headerBytesRead = r0
            r0 = 1
            r6.currentState = r0
            return
    }

    private void readAtomHeader() throws java.io.IOException {
            r10 = this;
            java.io.RandomAccessFile r0 = r10.input
            long r0 = r0.getFilePointer()
            long r2 = r10.moovEndPos
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L16
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L16
            r0 = 3
            r10.currentState = r0
            return
        L16:
            java.io.RandomAccessFile r2 = r10.input
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.atomHeader
            byte[] r3 = r3.data
            r6 = 0
            r7 = 8
            r2.readFully(r3, r6, r7)
            int r2 = r10.headerBytesRead
            if (r2 != 0) goto L3d
            r10.headerBytesRead = r7
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r10.atomHeader
            r2.setPosition(r6)
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r10.atomHeader
            long r2 = r2.readUnsignedInt()
            r10.atomSize = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r10.atomHeader
            int r2 = r2.readInt()
            r10.atomType = r2
        L3d:
            long r2 = r10.atomSize
            r8 = 1
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 != 0) goto L5c
            java.io.RandomAccessFile r2 = r10.input
            com.google.android.exoplayer2.util.ParsableByteArray r3 = r10.atomHeader
            byte[] r3 = r3.data
            r2.readFully(r3, r7, r7)
            int r2 = r10.headerBytesRead
            int r2 = r2 + r7
            r10.headerBytesRead = r2
            com.google.android.exoplayer2.util.ParsableByteArray r2 = r10.atomHeader
            long r2 = r2.readUnsignedLongToLong()
            r10.atomSize = r2
            goto L73
        L5c:
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L73
            java.io.RandomAccessFile r2 = r10.input
            long r2 = r2.length()
            java.io.RandomAccessFile r4 = r10.input
            long r4 = r4.getFilePointer()
            long r2 = r2 - r4
            int r4 = r10.headerBytesRead
            long r4 = (long) r4
            long r2 = r2 + r4
            r10.atomSize = r2
        L73:
            long r2 = r10.atomSize
            int r4 = r10.headerBytesRead
            long r4 = (long) r4
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L96
            int r2 = r10.atomType
            boolean r2 = shouldProcessAtom(r2)
            if (r2 == 0) goto L88
            r0 = 2
            r10.currentState = r0
            return
        L88:
            java.io.RandomAccessFile r2 = r10.input
            long r3 = r10.atomSize
            long r0 = r0 + r3
            r2.seek(r0)
            r10.headerBytesRead = r6
            r0 = 1
            r10.currentState = r0
            return
        L96:
            com.google.android.exoplayer2.ParserException r10 = new com.google.android.exoplayer2.ParserException
            java.lang.String r0 = "Invalid atom size"
            r10.<init>(r0)
            throw r10
    }

    private static boolean shouldProcessAtom(int r1) {
            r0 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r1 == r0) goto L26
            r0 = 1953653099(0x7472616b, float:7.681346E31)
            if (r1 == r0) goto L26
            r0 = 1953196132(0x746b6864, float:7.46037E31)
            if (r1 == r0) goto L26
            r0 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r1 == r0) goto L26
            r0 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r1 == r0) goto L26
            r0 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r1 == r0) goto L26
            r0 = 1937011556(0x73747364, float:1.9367383E31)
            if (r1 != r0) goto L24
            goto L26
        L24:
            r1 = 0
            return r1
        L26:
            r1 = 1
            return r1
    }

    public void processAsset(java.util.Map<java.lang.Integer, byte[]> r5, java.util.Map<java.lang.Integer, byte[]> r6) throws java.io.IOException {
            r4 = this;
            java.io.File r0 = r4.assetFile
            boolean r0 = r0.exists()
            if (r0 == 0) goto L67
            java.io.File r0 = r4.assetFile
            boolean r0 = r0.canWrite()
            if (r0 == 0) goto L67
            java.io.File r0 = r4.assetFile
            boolean r0 = com.apple.android.music.playback.util.Mp4Util.isMp4(r0)
            if (r0 != 0) goto L19
            goto L67
        L19:
            if (r5 == 0) goto L67
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L22
            goto L67
        L22:
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L4d
            java.io.File r2 = r4.assetFile     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = "rw"
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L4d
            r4.input = r1     // Catch: java.lang.Throwable -> L4d
            r4.sinfs1 = r5     // Catch: java.lang.Throwable -> L4d
            r4.sinfs2 = r6     // Catch: java.lang.Throwable -> L4d
            r5 = 1
            r4.currentState = r5     // Catch: java.lang.Throwable -> L4d
            com.google.android.exoplayer2.util.ParsableByteArray r6 = new com.google.android.exoplayer2.util.ParsableByteArray     // Catch: java.lang.Throwable -> L4d
            r1 = 16
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L4d
            r4.atomHeader = r6     // Catch: java.lang.Throwable -> L4d
        L3e:
            int r6 = r4.currentState     // Catch: java.lang.Throwable -> L4d
            r1 = 3
            if (r6 == r1) goto L53
            if (r6 == r5) goto L4f
            r1 = 2
            if (r6 == r1) goto L49
            goto L3e
        L49:
            r4.readAtom()     // Catch: java.lang.Throwable -> L4d
            goto L3e
        L4d:
            r5 = move-exception
            goto L5d
        L4f:
            r4.readAtomHeader()     // Catch: java.lang.Throwable -> L4d
            goto L3e
        L53:
            java.io.RandomAccessFile r5 = r4.input
            if (r5 == 0) goto L67
            r5.close()     // Catch: java.io.IOException -> L67
            r4.input = r0     // Catch: java.io.IOException -> L67
            return
        L5d:
            java.io.RandomAccessFile r6 = r4.input
            if (r6 == 0) goto L66
            r6.close()     // Catch: java.io.IOException -> L66
            r4.input = r0     // Catch: java.io.IOException -> L66
        L66:
            throw r5
        L67:
            return
    }
}

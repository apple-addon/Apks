package com.google.android.exoplayer2.metadata.scte35;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SpliceInsertCommand extends com.google.android.exoplayer2.metadata.scte35.SpliceCommand {
    public static final android.os.Parcelable.Creator<com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand> CREATOR = null;
    public final boolean autoReturn;
    public final int availNum;
    public final int availsExpected;
    public final long breakDurationUs;
    public final java.util.List<com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand.ComponentSplice> componentSpliceList;
    public final boolean outOfNetworkIndicator;
    public final boolean programSpliceFlag;
    public final long programSplicePlaybackPositionUs;
    public final long programSplicePts;
    public final boolean spliceEventCancelIndicator;
    public final long spliceEventId;
    public final boolean spliceImmediateFlag;
    public final int uniqueProgramId;


    /* JADX INFO: compiled from: MusicApp */
    public static final class ComponentSplice {
        public final long componentSplicePlaybackPositionUs;
        public final long componentSplicePts;
        public final int componentTag;

        private ComponentSplice(int r1, long r2, long r4) {
                r0 = this;
                r0.<init>()
                r0.componentTag = r1
                r0.componentSplicePts = r2
                r0.componentSplicePlaybackPositionUs = r4
                return
        }

        public /* synthetic */ ComponentSplice(int r1, long r2, long r4, com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand.AnonymousClass1 r6) {
                r0 = this;
                r0.<init>(r1, r2, r4)
                return
        }

        public static com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand.ComponentSplice createFromParcel(android.os.Parcel r6) {
                com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$ComponentSplice r0 = new com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$ComponentSplice
                int r1 = r6.readInt()
                long r2 = r6.readLong()
                long r4 = r6.readLong()
                r0.<init>(r1, r2, r4)
                return r0
        }

        public void writeToParcel(android.os.Parcel r3) {
                r2 = this;
                int r0 = r2.componentTag
                r3.writeInt(r0)
                long r0 = r2.componentSplicePts
                r3.writeLong(r0)
                long r0 = r2.componentSplicePlaybackPositionUs
                r3.writeLong(r0)
                return
        }
    }

    static {
            com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$1 r0 = new com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$1
            r0.<init>()
            com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand.CREATOR = r0
            return
    }

    private SpliceInsertCommand(long r1, boolean r3, boolean r4, boolean r5, boolean r6, long r7, long r9, java.util.List<com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand.ComponentSplice> r11, boolean r12, long r13, int r15, int r16, int r17) {
            r0 = this;
            r0.<init>()
            r0.spliceEventId = r1
            r0.spliceEventCancelIndicator = r3
            r0.outOfNetworkIndicator = r4
            r0.programSpliceFlag = r5
            r0.spliceImmediateFlag = r6
            r0.programSplicePts = r7
            r0.programSplicePlaybackPositionUs = r9
            java.util.List r1 = java.util.Collections.unmodifiableList(r11)
            r0.componentSpliceList = r1
            r0.autoReturn = r12
            r0.breakDurationUs = r13
            r0.uniqueProgramId = r15
            r1 = r16
            r0.availNum = r1
            r1 = r17
            r0.availsExpected = r1
            return
    }

    private SpliceInsertCommand(android.os.Parcel r7) {
            r6 = this;
            r6.<init>()
            long r0 = r7.readLong()
            r6.spliceEventId = r0
            byte r0 = r7.readByte()
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L13
            r0 = r2
            goto L14
        L13:
            r0 = r1
        L14:
            r6.spliceEventCancelIndicator = r0
            byte r0 = r7.readByte()
            if (r0 != r2) goto L1e
            r0 = r2
            goto L1f
        L1e:
            r0 = r1
        L1f:
            r6.outOfNetworkIndicator = r0
            byte r0 = r7.readByte()
            if (r0 != r2) goto L29
            r0 = r2
            goto L2a
        L29:
            r0 = r1
        L2a:
            r6.programSpliceFlag = r0
            byte r0 = r7.readByte()
            if (r0 != r2) goto L34
            r0 = r2
            goto L35
        L34:
            r0 = r1
        L35:
            r6.spliceImmediateFlag = r0
            long r3 = r7.readLong()
            r6.programSplicePts = r3
            long r3 = r7.readLong()
            r6.programSplicePlaybackPositionUs = r3
            int r0 = r7.readInt()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r0)
            r4 = r1
        L4d:
            if (r4 >= r0) goto L59
            com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$ComponentSplice r5 = com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand.ComponentSplice.createFromParcel(r7)
            r3.add(r5)
            int r4 = r4 + 1
            goto L4d
        L59:
            java.util.List r0 = java.util.Collections.unmodifiableList(r3)
            r6.componentSpliceList = r0
            byte r0 = r7.readByte()
            if (r0 != r2) goto L66
            r1 = r2
        L66:
            r6.autoReturn = r1
            long r0 = r7.readLong()
            r6.breakDurationUs = r0
            int r0 = r7.readInt()
            r6.uniqueProgramId = r0
            int r0 = r7.readInt()
            r6.availNum = r0
            int r7 = r7.readInt()
            r6.availsExpected = r7
            return
    }

    public /* synthetic */ SpliceInsertCommand(android.os.Parcel r1, com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand.AnonymousClass1 r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand parseFromSection(com.google.android.exoplayer2.util.ParsableByteArray r25, long r26, com.google.android.exoplayer2.util.TimestampAdjuster r28) {
            r0 = r28
            long r1 = r25.readUnsignedInt()
            int r3 = r25.readUnsignedByte()
            r3 = r3 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto L10
            r3 = 1
            goto L11
        L10:
            r3 = 0
        L11:
            java.util.List r6 = java.util.Collections.EMPTY_LIST
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 != 0) goto Lc3
            int r9 = r25.readUnsignedByte()
            r10 = r9 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L24
            r10 = 1
            goto L25
        L24:
            r10 = 0
        L25:
            r11 = r9 & 64
            if (r11 == 0) goto L2b
            r11 = 1
            goto L2c
        L2b:
            r11 = 0
        L2c:
            r12 = r9 & 32
            if (r12 == 0) goto L32
            r12 = 1
            goto L33
        L32:
            r12 = 0
        L33:
            r9 = r9 & 16
            if (r9 == 0) goto L39
            r9 = 1
            goto L3a
        L39:
            r9 = 0
        L3a:
            if (r11 == 0) goto L43
            if (r9 != 0) goto L43
            long r13 = com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand.parseSpliceTime(r25, r26)
            goto L44
        L43:
            r13 = r7
        L44:
            if (r11 != 0) goto L7c
            int r6 = r25.readUnsignedByte()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>(r6)
            r4 = 0
        L50:
            if (r4 >= r6) goto L7b
            int r18 = r25.readUnsignedByte()
            if (r9 != 0) goto L61
            long r19 = com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand.parseSpliceTime(r25, r26)
            r24 = r6
            r5 = r19
            goto L64
        L61:
            r24 = r6
            r5 = r7
        L64:
            com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$ComponentSplice r17 = new com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$ComponentSplice
            long r21 = r0.adjustTsTimestamp(r5)
            r23 = 0
            r19 = r5
            r17.<init>(r18, r19, r21, r23)
            r5 = r17
            r15.add(r5)
            int r4 = r4 + 1
            r6 = r24
            goto L50
        L7b:
            r6 = r15
        L7c:
            if (r12 == 0) goto La6
            int r4 = r25.readUnsignedByte()
            long r4 = (long) r4
            r7 = 128(0x80, double:6.3E-322)
            long r7 = r7 & r4
            r17 = 0
            int r7 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            if (r7 == 0) goto L8f
            r16 = 1
            goto L91
        L8f:
            r16 = 0
        L91:
            r7 = 1
            long r4 = r4 & r7
            r7 = 32
            long r4 = r4 << r7
            long r7 = r25.readUnsignedInt()
            long r4 = r4 | r7
            r7 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 * r7
            r7 = 90
            long r7 = r4 / r7
            r5 = r16
            goto La7
        La6:
            r5 = 0
        La7:
            int r4 = r25.readUnsignedShort()
            int r12 = r25.readUnsignedByte()
            int r15 = r25.readUnsignedByte()
            r16 = r13
            r13 = r7
            r7 = r16
            r16 = r12
            r17 = r15
            r15 = r4
            r12 = r5
            r4 = r10
            r5 = r11
            r11 = r6
            r6 = r9
            goto Lce
        Lc3:
            r11 = r6
            r13 = r7
            r4 = 0
            r5 = 0
            r6 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r17 = 0
        Lce:
            com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand r9 = new com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand
            long r18 = r0.adjustTsTimestamp(r7)
            r0 = r9
            r9 = r18
            r0.<init>(r1, r3, r4, r5, r6, r7, r9, r11, r12, r13, r15, r16, r17)
            return r0
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            long r0 = r2.spliceEventId
            r3.writeLong(r0)
            boolean r4 = r2.spliceEventCancelIndicator
            byte r4 = (byte) r4
            r3.writeByte(r4)
            boolean r4 = r2.outOfNetworkIndicator
            byte r4 = (byte) r4
            r3.writeByte(r4)
            boolean r4 = r2.programSpliceFlag
            byte r4 = (byte) r4
            r3.writeByte(r4)
            boolean r4 = r2.spliceImmediateFlag
            byte r4 = (byte) r4
            r3.writeByte(r4)
            long r0 = r2.programSplicePts
            r3.writeLong(r0)
            long r0 = r2.programSplicePlaybackPositionUs
            r3.writeLong(r0)
            java.util.List<com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$ComponentSplice> r4 = r2.componentSpliceList
            int r4 = r4.size()
            r3.writeInt(r4)
            r0 = 0
        L31:
            if (r0 >= r4) goto L41
            java.util.List<com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$ComponentSplice> r1 = r2.componentSpliceList
            java.lang.Object r1 = r1.get(r0)
            com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand$ComponentSplice r1 = (com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand.ComponentSplice) r1
            r1.writeToParcel(r3)
            int r0 = r0 + 1
            goto L31
        L41:
            boolean r4 = r2.autoReturn
            byte r4 = (byte) r4
            r3.writeByte(r4)
            long r0 = r2.breakDurationUs
            r3.writeLong(r0)
            int r4 = r2.uniqueProgramId
            r3.writeInt(r4)
            int r4 = r2.availNum
            r3.writeInt(r4)
            int r2 = r2.availsExpected
            r3.writeInt(r2)
            return
    }
}

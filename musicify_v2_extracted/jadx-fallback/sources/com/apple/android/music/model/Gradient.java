package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0019¨\u0006*"}, d2 = {"Lcom/apple/android/music/model/Gradient;", "Ljava/io/Serializable;", "", "y2", "", "color", "<init>", "(Ljava/lang/Float;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Float;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/Gradient;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/Float;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/lang/Float;Ljava/lang/String;)Lcom/apple/android/music/model/Gradient;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Float;", "getY2", "Ljava/lang/String;", "getColor", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Gradient implements java.io.Serializable {
    public static final com.apple.android.music.model.Gradient.Companion Companion = null;
    private final java.lang.String color;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private final java.lang.Float f45530y2;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/Gradient$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/Gradient;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.model.Gradient> serializer() {
                r0 = this;
                com.apple.android.music.model.Gradient$$serializer r0 = com.apple.android.music.model.Gradient$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.Gradient$Companion r0 = new com.apple.android.music.model.Gradient$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.Gradient.Companion = r0
            return
    }

    public Gradient() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public /* synthetic */ Gradient(int r2, java.lang.Float r3, java.lang.String r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.f45530y2 = r0
            goto Ld
        Lb:
            r1.f45530y2 = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.color = r0
            return
        L14:
            r1.color = r4
            return
    }

    public Gradient(java.lang.Float r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f45530y2 = r1
            r0.color = r2
            return
    }

    public /* synthetic */ Gradient(java.lang.Float r2, java.lang.String r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public static /* synthetic */ com.apple.android.music.model.Gradient copy$default(com.apple.android.music.model.Gradient r0, java.lang.Float r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.Float r1 = r0.f45530y2
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.String r2 = r0.color
        Lc:
            com.apple.android.music.model.Gradient r0 = r0.copy(r1, r2)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.Gradient r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.Float r0 = r3.f45530y2
            if (r0 == 0) goto L13
        Lb:
            fk.B r0 = fk.B.f58260a
            java.lang.Float r1 = r3.f45530y2
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.color
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.color
            r1 = 1
            r4.Z(r5, r1, r0, r3)
        L26:
            return
    }

    public final java.lang.Float component1() {
            r0 = this;
            java.lang.Float r0 = r0.f45530y2
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.color
            return r0
    }

    public final com.apple.android.music.model.Gradient copy(java.lang.Float r1, java.lang.String r2) {
            r0 = this;
            com.apple.android.music.model.Gradient r0 = new com.apple.android.music.model.Gradient
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.model.Gradient
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.model.Gradient r5 = (com.apple.android.music.model.Gradient) r5
            java.lang.Float r1 = r4.f45530y2
            java.lang.Float r3 = r5.f45530y2
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r4 = r4.color
            java.lang.String r5 = r5.color
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.String getColor() {
            r0 = this;
            java.lang.String r0 = r0.color
            return r0
    }

    public final java.lang.Float getY2() {
            r0 = this;
            java.lang.Float r0 = r0.f45530y2
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.Float r0 = r2.f45530y2
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r2.color
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.Float r0 = r3.f45530y2
            java.lang.String r3 = r3.color
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Gradient(y2="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", color="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}

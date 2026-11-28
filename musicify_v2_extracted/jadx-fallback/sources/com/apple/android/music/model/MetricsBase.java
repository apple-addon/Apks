package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003BC\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u0012\u0004\b\u0018\u0010\u0003R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/model/MetricsBase;", "", "<init>", "()V", "", "seen0", "pageDetails", "", "pageType", "page", "pageId", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/MetricsBase;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/Object;", "getPageDetails$annotations", "Ljava/lang/String;", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class MetricsBase {
    public static final com.apple.android.music.model.MetricsBase.Companion Companion = null;
    public java.lang.String page;
    public java.lang.Object pageDetails;
    public java.lang.String pageId;
    public java.lang.String pageType;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/MetricsBase$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/MetricsBase;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.model.MetricsBase> serializer() {
                r0 = this;
                com.apple.android.music.model.MetricsBase$$serializer r0 = com.apple.android.music.model.MetricsBase$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.MetricsBase$Companion r0 = new com.apple.android.music.model.MetricsBase$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.MetricsBase.Companion = r0
            return
    }

    public MetricsBase() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ MetricsBase(int r2, java.lang.Object r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, fk.k0 r7) {
            r1 = this;
            r1.<init>()
            r7 = r2 & 1
            r0 = 0
            if (r7 != 0) goto Lb
            r1.pageDetails = r0
            goto Ld
        Lb:
            r1.pageDetails = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.pageType = r0
            goto L16
        L14:
            r1.pageType = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.page = r0
            goto L1f
        L1d:
            r1.page = r5
        L1f:
            r2 = r2 & 8
            if (r2 != 0) goto L26
            r1.pageId = r0
            return
        L26:
            r1.pageId = r6
            return
    }

    @p044bk.h(with = com.apple.android.music.typeadapter.SerializationUtils.AnyValueSerializer.class)
    public static /* synthetic */ void getPageDetails$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.MetricsBase r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.Object r0 = r3.pageDetails
            if (r0 == 0) goto L13
        Lb:
            com.apple.android.music.typeadapter.SerializationUtils$AnyValueSerializer r0 = com.apple.android.music.typeadapter.SerializationUtils.AnyValueSerializer.INSTANCE
            java.lang.Object r1 = r3.pageDetails
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.pageType
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.pageType
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r0 = r3.page
            if (r0 == 0) goto L39
        L31:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.page
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            java.lang.String r0 = r3.pageId
            if (r0 == 0) goto L4c
        L44:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.pageId
            r1 = 3
            r4.Z(r5, r1, r0, r3)
        L4c:
            return
    }
}

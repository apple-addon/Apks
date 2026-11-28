package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class CollectionNotesBottomSheetFragment$sam$androidx_lifecycle_Observer$0 implements androidx.lifecycle.K, kotlin.jvm.internal.InterfaceC5264h {
    private final /* synthetic */ p308oi.l function;

    public CollectionNotesBottomSheetFragment$sam$androidx_lifecycle_Observer$0(p308oi.l r2) {
            r1 = this;
            java.lang.String r0 = "function"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.function = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.lifecycle.K
            r1 = 0
            if (r0 == 0) goto L18
            boolean r0 = r3 instanceof kotlin.jvm.internal.InterfaceC5264h
            if (r0 == 0) goto L18
            ai.f r2 = r2.getFunctionDelegate()
            kotlin.jvm.internal.h r3 = (kotlin.jvm.internal.InterfaceC5264h) r3
            ai.f r3 = r3.getFunctionDelegate()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
        L18:
            return r1
    }

    @Override // kotlin.jvm.internal.InterfaceC5264h
    public final p020ai.InterfaceC2826f<?> getFunctionDelegate() {
            r0 = this;
            oi.l r0 = r0.function
            return r0
    }

    public final int hashCode() {
            r0 = this;
            ai.f r0 = r0.getFunctionDelegate()
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.lifecycle.K
    public final /* synthetic */ void onChanged(java.lang.Object r1) {
            r0 = this;
            oi.l r0 = r0.function
            r0.invoke(r1)
            return
    }
}

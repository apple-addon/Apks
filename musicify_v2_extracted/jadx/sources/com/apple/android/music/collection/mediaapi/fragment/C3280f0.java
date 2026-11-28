package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3280f0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f39136b;

    public /* synthetic */ C3280f0(String str, int i10) {
        this.f39135a = i10;
        this.f39136b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String str = this.f39136b;
        p447w1.L clearAndSetSemantics = (p447w1.L) obj;
        switch (this.f39135a) {
            case 0:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                if (str != null) {
                    p447w1.H.h(str, clearAndSetSemantics);
                }
                break;
            default:
                p447w1.H.l(str, clearAndSetSemantics);
                break;
        }
        return Unit.f62964a;
    }
}

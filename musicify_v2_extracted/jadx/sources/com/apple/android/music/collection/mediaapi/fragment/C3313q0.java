package com.apple.android.music.collection.mediaapi.fragment;

import X.C2677d;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3313q0 implements p308oi.r<X.K, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditCoverFragment f39261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2677d f39262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f39263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f39264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<String, Unit> f39265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39266f;

    public C3313q0(PlaylistEditCoverFragment playlistEditCoverFragment, C2677d c2677d, boolean z10, int i10, p308oi.l lVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f39261a = playlistEditCoverFragment;
        this.f39262b = c2677d;
        this.f39263c = z10;
        this.f39264d = i10;
        this.f39265e = lVar;
        this.f39266f = interfaceC7000t0;
    }

    @Override // p308oi.r
    public final Unit invoke(X.K k10, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        X.K HorizontalPager = k10;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(HorizontalPager, "$this$HorizontalPager");
        HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
        List list = (List) this.f39266f.getValue();
        p277n7.a.C0776a c0776a = list != null ? (p277n7.a.C0776a) p042bi.v.e0(iIntValue, list) : null;
        if (c0776a != null) {
            boolean z10 = this.f39263c && iIntValue == this.f39264d;
            this.f39261a.s1(c0776a, iIntValue, this.f39262b, z10, this.f39265e, interfaceC6988n2, iIntValue2 & 112);
        }
        return Unit.f62964a;
    }
}

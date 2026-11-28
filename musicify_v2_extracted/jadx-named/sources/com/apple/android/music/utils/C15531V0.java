package com.apple.android.music.utils;

import androidx.lifecycle.C9190x;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import p292Nj.C4101g;
import p292Nj.InterfaceC4124r0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.utils.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15531V0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F f52571a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9190x f52572b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f52573c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l f52574d;

    public /* synthetic */ C15531V0(C19964F c19964f, C9190x c9190x, long j10, InterfaceC21233l interfaceC21233l) {
        this.f52571a = c19964f;
        this.f52572b = c9190x;
        this.f52573c = j10;
        this.f52574d = interfaceC21233l;
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [Nj.J0, T] */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C19964F c19964f = this.f52571a;
        InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) c19964f.f64587a;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        c19964f.f64587a = C4101g.m6221c(this.f52572b, null, null, new C15537Y0(this.f52573c, this.f52574d, obj, null), 3);
        return Unit.f64582a;
    }
}

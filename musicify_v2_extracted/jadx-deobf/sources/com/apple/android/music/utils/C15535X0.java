package com.apple.android.music.utils;

import androidx.lifecycle.C9190x;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.replayinapp.C14523p;
import com.apple.android.music.replayinapp.InterfaceC14525r;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import p116F7.C1335r;
import p292Nj.C4101g;
import p292Nj.InterfaceC4124r0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p930wa.InterfaceC24556B0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.utils.X0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15535X0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52584a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f52585b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f52586c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l f52587d;

    public /* synthetic */ C15535X0(InterfaceC14525r.c cVar, InterfaceC24556B0 interfaceC24556B0, InterfaceC21233l interfaceC21233l, int i10) {
        this.f52585b = cVar;
        this.f52586c = interfaceC24556B0;
        this.f52587d = interfaceC21233l;
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [Nj.J0, T] */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52584a) {
            case 0:
                long jLongValue = ((Long) obj).longValue();
                C19964F c19964f = (C19964F) this.f52585b;
                InterfaceC4124r0 interfaceC4124r0 = (InterfaceC4124r0) c19964f.f64587a;
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.mo6132a(null);
                }
                c19964f.f64587a = C4101g.m6221c((C9190x) this.f52586c, null, null, new C15539Z0(jLongValue, (C1335r) this.f52587d, obj2, null), 3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                InterfaceC24556B0 interfaceC24556B0 = (InterfaceC24556B0) this.f52586c;
                InterfaceC21233l interfaceC21233l = this.f52587d;
                C14523p.m18818a((InterfaceC14525r.c) this.f52585b, interfaceC24556B0, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C15535X0(C19964F c19964f, C9190x c9190x, C1335r c1335r) {
        this.f52585b = c19964f;
        this.f52586c = c9190x;
        this.f52587d = c1335r;
    }
}

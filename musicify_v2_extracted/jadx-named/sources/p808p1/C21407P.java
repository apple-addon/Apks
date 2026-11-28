package p808p1;

import ai.C8531h;
import ai.C8541r;
import android.view.View;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.concurrent.atomic.AtomicReference;
import p089E1.C0954N;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p294O0.C4283l;
import p294O0.C4284m;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: p1.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21407P implements InterfaceC21419V0, InterfaceC4052G {

    /* JADX INFO: renamed from: a */
    public final View f69513a;

    /* JADX INFO: renamed from: b */
    public final C0954N f69514b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4052G f69515c;

    /* JADX INFO: renamed from: d */
    public final AtomicReference<C4283l<C21388F0>> f69516d = new AtomicReference<>(null);

    public C21407P(View view, C0954N c0954n, InterfaceC4052G interfaceC4052G) {
        this.f69513a = view;
        this.f69514b = c0954n;
        this.f69515c = interfaceC4052G;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p808p1.InterfaceC21417U0
    /* JADX INFO: renamed from: a */
    public final EnumC18475a mo28154a(InterfaceC21408P0 interfaceC21408P0, AbstractC18775c abstractC18775c) {
        C21401M c21401m;
        if (abstractC18775c instanceof C21401M) {
            c21401m = (C21401M) abstractC18775c;
            int i10 = c21401m.f69502c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21401m.f69502c = i10 - Integer.MIN_VALUE;
            } else {
                c21401m = new C21401M(this, abstractC18775c);
            }
        } else {
            c21401m = new C21401M(this, abstractC18775c);
        }
        Object obj = c21401m.f69500a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21401m.f69502c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            AtomicReference<C4283l<C21388F0>> atomicReference = this.f69516d;
            C21403N c21403n = new C21403N(interfaceC21408P0, this);
            C21405O c21405o = new C21405O(this, null);
            c21401m.f69502c = 1;
            if (C4054H.m6146e(new C4284m(c21403n, atomicReference, c21405o, null), c21401m) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }

    @Override // p292Nj.InterfaceC4052G
    public final InterfaceC18310e getCoroutineContext() {
        return this.f69515c.getCoroutineContext();
    }

    @Override // p808p1.InterfaceC21417U0
    public final View getView() {
        return this.f69513a;
    }
}

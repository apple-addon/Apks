package com.apple.android.music.replayinapp;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p418U.InterfaceC6518d;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14516i implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC14526s f49872a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f49873b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f49874c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<InterfaceC20458A, Unit> f49875d;

    /* JADX WARN: Multi-variable type inference failed */
    public C14516i(InterfaceC14526s interfaceC14526s, MediaEntity mediaEntity, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l, InterfaceC21233l<? super InterfaceC20458A, Unit> interfaceC21233l2) {
        this.f49872a = interfaceC14526s;
        this.f49873b = mediaEntity;
        this.f49874c = interfaceC21233l;
        this.f49875d = interfaceC21233l2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C14512e.m18815a((InterfaceC14526s.d) this.f49872a, this.f49873b, this.f49874c, this.f49875d, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}

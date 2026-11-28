package com.apple.android.music.library3;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: com.apple.android.music.library3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12992j implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45876a;

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC6952x itemsIndexed = (InterfaceC6952x) obj;
        ((Integer) obj2).intValue();
        int i10 = LibraryComposeContentFragment.f45610U;
        C19981l.m26525g(itemsIndexed, "$this$itemsIndexed");
        C19981l.m26525g((MediaEntity) obj3, "<unused var>");
        return new C6929c(C1710a.m2888b(12 / this.f45876a));
    }
}

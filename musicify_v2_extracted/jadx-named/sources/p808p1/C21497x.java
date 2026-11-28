package p808p1;

import android.content.res.Resources;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;
import p921w1.C24284y;

/* JADX INFO: renamed from: p1.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21497x extends AbstractC19983n implements InterfaceC21233l<C24284y, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Resources f69738a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21497x(Resources resources) {
        super(1);
        this.f69738a = resources;
    }

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(C24284y c24284y) {
        return Boolean.valueOf(C21491v.m28198b(c24284y, this.f69738a));
    }
}

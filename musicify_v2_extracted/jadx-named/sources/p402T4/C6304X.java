package p402T4;

import androidx.paging.AbstractC9345x;
import androidx.paging.C9308b;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6304X extends AbstractC19983n implements InterfaceC21233l<WeakReference<InterfaceC21237p<? super EnumC6285D, ? super AbstractC9345x, ? extends Unit>>, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9308b f21179a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6304X(C9308b c9308b) {
        super(1);
        this.f21179a = c9308b;
    }

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(WeakReference<InterfaceC21237p<? super EnumC6285D, ? super AbstractC9345x, ? extends Unit>> weakReference) {
        WeakReference<InterfaceC21237p<? super EnumC6285D, ? super AbstractC9345x, ? extends Unit>> it = weakReference;
        C19981l.m26525g(it, "it");
        return Boolean.valueOf(it.get() == null || it.get() == this.f21179a);
    }
}

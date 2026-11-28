package androidx.core.widget;

import android.os.Parcel;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: androidx.core.widget.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8862b extends AbstractC19983n implements InterfaceC21233l<Parcel, RemoteViewsCompatService.C8859a> {

    /* JADX INFO: renamed from: a */
    public static final C8862b f30996a = new C8862b(1);

    @Override // p803oi.InterfaceC21233l
    public final RemoteViewsCompatService.C8859a invoke(Parcel parcel) {
        Parcel it = parcel;
        C19981l.m26525g(it, "it");
        return new RemoteViewsCompatService.C8859a(it);
    }
}

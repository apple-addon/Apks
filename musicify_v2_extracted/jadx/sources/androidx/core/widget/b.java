package androidx.core.widget;

import android.os.Parcel;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements l<Parcel, RemoteViewsCompatService.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f30543a = new b(1);

    @Override // p308oi.l
    public final RemoteViewsCompatService.a invoke(Parcel parcel) {
        Parcel it = parcel;
        kotlin.jvm.internal.l.g(it, "it");
        return new RemoteViewsCompatService.a(it);
    }
}

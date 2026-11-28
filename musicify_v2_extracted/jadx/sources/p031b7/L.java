package p031b7;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.RadioMediaProvider", f = "RadioMediaProvider.kt", l = {484}, m = "fetchAndFilterGroupingResponseByName")
public final class L extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public H f35164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f35165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f35166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Y f35167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35168e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(Y y10, c cVar) {
        super(cVar);
        this.f35167d = y10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35166c = obj;
        this.f35168e |= Integer.MIN_VALUE;
        return this.f35167d.d(null, this);
    }
}

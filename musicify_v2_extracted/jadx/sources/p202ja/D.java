package p202ja;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.DownloadPreferencesManager", f = "DownloadPreferencesManager.kt", l = {318}, m = "getDownloadStorageLocation")
public final class D extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J f60408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f60409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J f60410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60411d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(J j10, c cVar) {
        super(cVar);
        this.f60410c = j10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60409b = obj;
        this.f60411d |= Integer.MIN_VALUE;
        return this.f60410c.b(this);
    }
}

package p031b7;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {552}, m = "checkLibraryForDownloads")
public final class C3072j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f35293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35294c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3072j(B b10, c cVar) {
        super(cVar);
        this.f35293b = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35292a = obj;
        this.f35294c |= Integer.MIN_VALUE;
        return this.f35293b.a(null, this);
    }
}

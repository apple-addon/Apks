package p202ja;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: ja.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager", f = "ConcertsPreferencesManager.kt", l = {332}, m = "getConcertNearbyCoordinate")
public final class C5146w extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f60995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60996c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5146w(r rVar, c cVar) {
        super(cVar);
        this.f60995b = rVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60994a = obj;
        this.f60996c |= Integer.MIN_VALUE;
        return this.f60995b.d(this);
    }
}

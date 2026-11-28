package p202ja;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: ja.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.ConcertsPreferencesManager", f = "ConcertsPreferencesManager.kt", l = {BR.reaction}, m = "getConcertRecentLocationsCoordinates")
public final class C5148x extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f60998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f60999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f61000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61001d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5148x(r rVar, c cVar) {
        super(cVar);
        this.f61000c = rVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60999b = obj;
        this.f61001d |= Integer.MIN_VALUE;
        return this.f61000c.e(this);
    }
}

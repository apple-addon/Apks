package p031b7;

import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.HomeMediaProvider", f = "HomeMediaProvider.kt", l = {113, 114, BR.hasCollab}, m = "provideChildrenForHome")
public final class C3070h extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3071i f35280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f35282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f35283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3071i f35284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35285f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3070h(C3071i c3071i, c cVar) {
        super(cVar);
        this.f35284e = c3071i;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35283d = obj;
        this.f35285f |= Integer.MIN_VALUE;
        return this.f35284e.f(0, this, null);
    }
}

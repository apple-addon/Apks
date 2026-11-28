package p031b7;

import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: b7.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {54, 55, 56, 141, 144, BR.forceLyricsButtonEnabled, BR.friendsSetting, BR.gradientColorOverride}, m = "provideChildrenForLibrary")
public final class C3081t extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B f35346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f35347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f35348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f35349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f35350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f35351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f35352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ B f35353h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35354j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3081t(B b10, c cVar) {
        super(cVar);
        this.f35353h = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35352g = obj;
        this.f35354j |= Integer.MIN_VALUE;
        return this.f35353h.k(0, this, null);
    }
}

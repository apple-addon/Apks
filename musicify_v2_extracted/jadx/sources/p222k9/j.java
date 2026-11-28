package p222k9;

import I.k1;
import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mapapi.MapApiImpl", f = "MapApiImpl.kt", l = {98, 113, BR.displayTextTitle, BR.displayTextTitle}, m = "searchAutocomplete")
public final class j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f62622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f62624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f62625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k1 f62626e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f62627f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k1 k1Var, c cVar) {
        super(cVar);
        this.f62626e = k1Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f62625d = obj;
        this.f62627f |= Integer.MIN_VALUE;
        return this.f62626e.d(this, null, null, null);
    }
}

package p401tc;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.radio.RadioWidgetRepository", f = "RadioWidgetRepository.kt", l = {44}, m = "queryLiveStations")
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f76235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f76236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76237c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, c cVar) {
        super(cVar);
        this.f76236b = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f76235a = obj;
        this.f76237c |= Integer.MIN_VALUE;
        return this.f76236b.j(this);
    }
}

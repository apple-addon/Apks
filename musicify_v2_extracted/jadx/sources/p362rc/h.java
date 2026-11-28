package p362rc;

import java.util.ArrayList;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.pins.PinsWidgetRepository", f = "PinsWidgetRepository.kt", l = {81, 86}, m = "queryAndCachePins")
public final class h extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f74924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f74925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f74926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f74927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74928e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, c cVar) {
        super(cVar);
        this.f74927d = kVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74926c = obj;
        this.f74928e |= Integer.MIN_VALUE;
        k kVar = k.f74939c;
        return this.f74927d.k(this);
    }
}

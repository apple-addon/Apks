package p362rc;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.pins.PinsWidgetRepository", f = "PinsWidgetRepository.kt", l = {142}, m = "queryLibraryPins")
public final class i extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f74929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f74930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f74931c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, c cVar) {
        super(cVar);
        this.f74930b = kVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74929a = obj;
        this.f74931c |= Integer.MIN_VALUE;
        return this.f74930b.l(this);
    }
}

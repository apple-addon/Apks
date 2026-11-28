package p362rc;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.pins.PinsWidgetRepository", f = "PinsWidgetRepository.kt", l = {54, 60}, m = "getOrPopulateCollectionItem")
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f74918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f74919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f74920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f74921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74922e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, c cVar) {
        super(cVar);
        this.f74921d = kVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74920c = obj;
        this.f74922e |= Integer.MIN_VALUE;
        return this.f74921d.i(null, this);
    }
}

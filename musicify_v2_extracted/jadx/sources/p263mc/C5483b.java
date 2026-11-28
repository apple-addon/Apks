package p263mc;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: mc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository", f = "BaseConfigurableWidgetRepository.kt", l = {72}, m = "getDataSource")
public final class C5483b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC5489h f65341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f65342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC5489h f65343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65344d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5483b(AbstractC5489h abstractC5489h, c cVar) {
        super(cVar);
        this.f65343c = abstractC5489h;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f65342b = obj;
        this.f65344d |= Integer.MIN_VALUE;
        return this.f65343c.a(0, this);
    }
}

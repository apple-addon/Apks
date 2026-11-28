package p951xa;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.jvm.internal.C19963E;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: xa.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.room.datasource.PathRoomPositionalDataSource", m24904f = "PathRoomPositionalDataSource.kt", m24905l = {331, 336, 340}, m24906m = "retryIO")
public final class C25080e<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public long f85574a;

    /* JADX INFO: renamed from: b */
    public float f85575b;

    /* JADX INFO: renamed from: c */
    public InterfaceC21233l f85576c;

    /* JADX INFO: renamed from: d */
    public C19963E f85577d;

    /* JADX INFO: renamed from: e */
    public int f85578e;

    /* JADX INFO: renamed from: f */
    public int f85579f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f85580g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C25077b f85581h;

    /* JADX INFO: renamed from: j */
    public int f85582j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25080e(C25077b c25077b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85581h = c25077b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85580g = obj;
        this.f85582j |= Integer.MIN_VALUE;
        return C25077b.m31175i(this.f85581h, 0, 0L, 0L, 0.0f, null, this);
    }
}

package p263mc;

import Z2.C2758i;
import android.content.Context;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: mc.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.BaseListWidgetRepository", f = "BaseListWidgetRepository.kt", l = {50, 53}, m = "setDataSource")
public final class C5491j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC5494m f65380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f65381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2758i f65382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f65384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC5494m f65385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f65386g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5491j(AbstractC5494m abstractC5494m, c cVar) {
        super(cVar);
        this.f65385f = abstractC5494m;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f65384e = obj;
        this.f65386g |= Integer.MIN_VALUE;
        return this.f65385f.h(0, this, null);
    }
}

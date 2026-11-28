package p312p1;

import android.content.res.Resources;
import kotlin.jvm.internal.n;
import p308oi.l;
import p447w1.y;

/* JADX INFO: renamed from: p1.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5691x extends n implements l<y, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Resources f68051a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5691x(Resources resources) {
        super(1);
        this.f68051a = resources;
    }

    @Override // p308oi.l
    public final Boolean invoke(y yVar) {
        return Boolean.valueOf(C5687v.b(yVar, this.f68051a));
    }
}

package p958xh;

import com.apple.android.music.p586ui.modal.EnumC15469u0;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import p295O1.InterfaceC4289c;

/* JADX INFO: renamed from: xh.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25156W<T> {

    /* JADX INFO: renamed from: a */
    public final int f85844a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4289c f85845b;

    /* JADX INFO: renamed from: c */
    public final float f85846c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f85847d;

    public C25156W(int i10, int i11, InterfaceC4289c density) {
        C19981l.m26525g(density, "density");
        this.f85844a = i10;
        this.f85845b = density;
        this.f85846c = i10 - i11;
        this.f85847d = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final void m31289a(EnumC15469u0 at, float f10) {
        C19981l.m26525g(at, "$this$at");
        this.f85847d.put(at, Float.valueOf(Math.max(f10, this.f85846c)));
    }
}

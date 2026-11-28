package p482xh;

import O1.c;
import com.apple.android.music.ui.modal.EnumC4126u0;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f83986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f83987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f83988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f83989d;

    public W(int i10, int i11, c density) {
        l.g(density, "density");
        this.f83986a = i10;
        this.f83987b = density;
        this.f83988c = i10 - i11;
        this.f83989d = new LinkedHashMap();
    }

    public final void a(EnumC4126u0 at, float f10) {
        l.g(at, "$this$at");
        this.f83989d.put(at, Float.valueOf(Math.max(f10, this.f83988c)));
    }
}

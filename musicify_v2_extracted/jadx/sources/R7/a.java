package R7;

import com.apple.android.music.common.C3466g;
import com.apple.android.music.common.w0;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a<T extends w0> extends C3466g implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T f16949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w0 f16950e;

    public a(T t9) {
        this.f16949d = t9;
        this.f41620c = new ArrayList(Arrays.asList(t9));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [R7.f, com.apple.android.music.common.w0] */
    @Override // R7.f
    public final String b() {
        ?? r10 = this.f16950e;
        return r10 == 0 ? "" : r10.b();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [R7.f, com.apple.android.music.common.w0] */
    @Override // R7.f
    public final int getViewCount() {
        ?? r10 = this.f16950e;
        if (r10 == 0) {
            return 0;
        }
        return r10.getViewCount();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [R7.f, com.apple.android.music.common.w0] */
    @Override // R7.f
    public final String j() {
        ?? r10 = this.f16950e;
        return r10 == 0 ? "" : r10.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(f fVar) {
        this.f16950e = (w0) fVar;
        this.f41620c = new ArrayList(Arrays.asList((w0) fVar, this.f16949d));
    }

    @Override // com.apple.android.music.common.w0
    public final void release() {
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void addObserver(Z6.f.a aVar) {
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void removeObserver(Z6.f.a aVar) {
    }
}

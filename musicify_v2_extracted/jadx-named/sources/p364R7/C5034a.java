package p364R7;

import com.apple.android.music.common.C11909g;
import com.apple.android.music.common.C12174w0;
import java.util.ArrayList;
import java.util.Arrays;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: R7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5034a<T extends C12174w0> extends C11909g implements InterfaceC5039f {

    /* JADX INFO: renamed from: d */
    public final T f17165d;

    /* JADX INFO: renamed from: e */
    public C12174w0 f17166e;

    public C5034a(T t9) {
        this.f17165d = t9;
        this.f42813c = new ArrayList(Arrays.asList(t9));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [R7.f, com.apple.android.music.common.w0] */
    @Override // p364R7.InterfaceC5039f
    /* JADX INFO: renamed from: b */
    public final String mo7340b() {
        ?? r10 = this.f17166e;
        return r10 == 0 ? "" : r10.mo7340b();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [R7.f, com.apple.android.music.common.w0] */
    @Override // p364R7.InterfaceC5039f
    public final int getViewCount() {
        ?? r10 = this.f17166e;
        if (r10 == 0) {
            return 0;
        }
        return r10.getViewCount();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [R7.f, com.apple.android.music.common.w0] */
    @Override // p364R7.InterfaceC5039f
    /* JADX INFO: renamed from: j */
    public final String mo7341j() {
        ?? r10 = this.f17166e;
        return r10 == 0 ? "" : r10.mo7341j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final void m7342r(InterfaceC5039f interfaceC5039f) {
        this.f17166e = (C12174w0) interfaceC5039f;
        this.f42813c = new ArrayList(Arrays.asList((C12174w0) interfaceC5039f, this.f17165d));
    }

    @Override // com.apple.android.music.common.C12174w0
    public final void release() {
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final void addObserver(InterfaceC8239f.a aVar) {
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final void removeObserver(InterfaceC8239f.a aVar) {
    }
}

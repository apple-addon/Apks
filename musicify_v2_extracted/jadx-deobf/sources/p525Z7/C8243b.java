package p525Z7;

import androidx.paging.AbstractC9315e0;
import java.util.List;

/* JADX INFO: renamed from: Z7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8243b implements AbstractC8245d.a<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28629a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f28630b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8242a f28631c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC9315e0.a f28632d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC8245d f28633e;

    public C8243b(AbstractC8245d abstractC8245d, int i10, int i11, C8242a c8242a, AbstractC9315e0.a aVar) {
        this.f28633e = abstractC8245d;
        this.f28629a = i10;
        this.f28630b = i11;
        this.f28631c = c8242a;
        this.f28632d = aVar;
    }

    @Override // p525Z7.AbstractC8245d.a
    /* JADX INFO: renamed from: b */
    public final void mo3616b(List<Object> list) {
        int i10 = this.f28629a;
        if (i10 == 0) {
            this.f28632d.mo13196b(i10, list);
            return;
        }
        this.f28633e.m10787p(0, this.f28630b - i10, this.f28631c, null);
    }
}

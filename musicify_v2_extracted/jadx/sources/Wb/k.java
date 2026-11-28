package Wb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p242la.C5328d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24914c;

    public /* synthetic */ k(Object obj, int i10, Object obj2) {
        this.f24912a = i10;
        this.f24913b = obj;
        this.f24914c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() throws Exception {
        switch (this.f24912a) {
            case 0:
                ((p308oi.l) this.f24913b).invoke((C2667a) this.f24914c);
                break;
            default:
                ((C5328d) this.f24913b).f63895d.invoke((MediaEntity) this.f24914c);
                break;
        }
        return Unit.f62964a;
    }
}

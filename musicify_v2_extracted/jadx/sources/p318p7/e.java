package p318p7;

import androidx.paging.AbstractC2935h;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.l;
import p413u3.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends AbstractC2935h.b<Integer, MediaEntity> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<MediaEntity> f68150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f68151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f68152c;

    public e(List entities, a aVar) {
        l.g(entities, "entities");
        this.f68150a = entities;
        this.f68151b = aVar;
    }

    @Override // androidx.paging.AbstractC2935h.b
    public final AbstractC2935h<Integer, MediaEntity> a() {
        f fVar = this.f68152c;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this.f68150a, this.f68151b);
        this.f68152c = fVar2;
        return fVar2;
    }
}

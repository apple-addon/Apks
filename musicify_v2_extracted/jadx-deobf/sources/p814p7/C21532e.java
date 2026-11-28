package p814p7;

import androidx.paging.AbstractC9320h;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p890u3.C23408a;

/* JADX INFO: renamed from: p7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21532e extends AbstractC9320h.b<Integer, MediaEntity> {

    /* JADX INFO: renamed from: a */
    public final List<MediaEntity> f69837a;

    /* JADX INFO: renamed from: b */
    public final C23408a f69838b;

    /* JADX INFO: renamed from: c */
    public C21533f f69839c;

    public C21532e(List entities, C23408a c23408a) {
        C19981l.m26525g(entities, "entities");
        this.f69837a = entities;
        this.f69838b = c23408a;
    }

    @Override // androidx.paging.AbstractC9320h.b
    /* JADX INFO: renamed from: a */
    public final AbstractC9320h<Integer, MediaEntity> mo10791a() {
        C21533f c21533f = this.f69839c;
        if (c21533f != null) {
            return c21533f;
        }
        C21533f c21533f2 = new C21533f(this.f69837a, this.f69838b);
        this.f69839c = c21533f2;
        return c21533f2;
    }
}

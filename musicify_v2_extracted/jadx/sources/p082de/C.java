package p082de;

import com.google.android.gms.common.api.Status;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements C4929h.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Status f56746a;

    public C(D d10, Status status) {
        this.f56746a = status;
        Objects.requireNonNull(d10);
    }

    @Override // p227ke.k
    public final Status d() {
        return this.f56746a;
    }
}

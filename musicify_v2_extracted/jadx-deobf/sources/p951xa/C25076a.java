package p951xa;

import androidx.lifecycle.MutableLiveData;
import androidx.paging.AbstractC9320h;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p890u3.C23408a;

/* JADX INFO: renamed from: xa.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25076a extends AbstractC9320h.b<Integer, MediaEntity> {

    /* JADX INFO: renamed from: a */
    public final String f85540a;

    /* JADX INFO: renamed from: b */
    public final Map<String, String> f85541b;

    /* JADX INFO: renamed from: c */
    public final MutableLiveData<C11590T0<Unit>> f85542c;

    /* JADX INFO: renamed from: d */
    public final C23408a f85543d;

    /* JADX INFO: renamed from: e */
    public final boolean f85544e;

    public C25076a(String str, Map mPathQueryParams, MutableLiveData mPaginationStatusResult, C23408a c23408a, boolean z10) {
        C19981l.m26525g(mPathQueryParams, "mPathQueryParams");
        C19981l.m26525g(mPaginationStatusResult, "mPaginationStatusResult");
        this.f85540a = str;
        this.f85541b = mPathQueryParams;
        this.f85542c = mPaginationStatusResult;
        this.f85543d = c23408a;
        this.f85544e = z10;
    }

    @Override // androidx.paging.AbstractC9320h.b
    /* JADX INFO: renamed from: a */
    public final AbstractC9320h<Integer, MediaEntity> mo10791a() {
        return new C25077b(this.f85540a, this.f85541b, this.f85542c, this.f85543d, this.f85544e);
    }
}

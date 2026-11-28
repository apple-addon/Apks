package p475xa;

import androidx.lifecycle.MutableLiveData;
import androidx.paging.AbstractC2935h;
import com.apple.android.music.common.T0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends AbstractC2935h.b<Integer, MediaEntity> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, String> f83687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData<T0<Unit>> f83688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p413u3.a f83689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f83690e;

    public a(String str, Map mPathQueryParams, MutableLiveData mPaginationStatusResult, p413u3.a aVar, boolean z10) {
        l.g(mPathQueryParams, "mPathQueryParams");
        l.g(mPaginationStatusResult, "mPaginationStatusResult");
        this.f83686a = str;
        this.f83687b = mPathQueryParams;
        this.f83688c = mPaginationStatusResult;
        this.f83689d = aVar;
        this.f83690e = z10;
    }

    @Override // androidx.paging.AbstractC2935h.b
    public final AbstractC2935h<Integer, MediaEntity> a() {
        return new b(this.f83686a, this.f83687b, this.f83688c, this.f83689d, this.f83690e);
    }
}

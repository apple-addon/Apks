package I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.ApproveCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.mediaservices.javanative.common.StringVector;
import java.util.Objects;
import kotlin.Pair;

/* JADX INFO: renamed from: I6.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1312h extends V<p472x6.a> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f7302i = a.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Pair<String, Boolean>[] f7305h;

    /* JADX INFO: renamed from: I6.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C1312h(int i10, com.apple.android.medialibrary.library.a aVar, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, M6.d dVar, Pair[] pairArr) {
        super(i10, f7302i, aVar);
        this.f7303f = sVMediaLibraryPtr;
        this.f7304g = dVar;
        this.f7305h = pairArr;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super p472x6.a> oVar) {
        ApproveCollaborationCallback approveCollaborationCallback = new ApproveCollaborationCallback(oVar, this.f7272d, this.f7271c);
        Pair<String, Boolean>[] pairArr = this.f7305h;
        StringVector.StringVectorNative stringVectorNative = new StringVector.StringVectorNative(pairArr.length);
        Int64Vector.Int64VectorNative int64VectorNative = new Int64Vector.Int64VectorNative();
        for (int i10 = 0; i10 < pairArr.length; i10++) {
            stringVectorNative.put(pairArr[i10].getFirst());
            long j10 = pairArr[i10].getSecond().booleanValue() ? 1L : 0L;
            String first = pairArr[i10].getFirst();
            Boolean second = pairArr[i10].getSecond();
            Objects.toString(first);
            Objects.toString(second);
            int64VectorNative.put(Long.valueOf(j10));
        }
        int length = pairArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            String first2 = pairArr[i11].getFirst();
            Boolean second2 = pairArr[i11].getSecond();
            long j11 = i11;
            stringVectorNative.get(j11);
            int64VectorNative.get(j11);
            Objects.toString(first2);
            Objects.toString(second2);
        }
        this.f7303f.get().approveCollaboration(this.f7304g.f12307a, stringVectorNative, int64VectorNative, approveCollaborationCallback);
        approveCollaborationCallback.deallocate();
    }
}

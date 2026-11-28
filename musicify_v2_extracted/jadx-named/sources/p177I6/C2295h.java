package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.ApproveCollaborationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.mediaservices.javanative.common.StringVector;
import java.util.Objects;
import kotlin.Pair;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;
import p947x6.C24914a;

/* JADX INFO: renamed from: I6.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2295h extends AbstractC2287V<C24914a> {

    /* JADX INFO: renamed from: i */
    public static final String f7377i = a.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7378f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7379g;

    /* JADX INFO: renamed from: h */
    public final Pair<String, Boolean>[] f7380h;

    /* JADX INFO: renamed from: I6.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C2295h(int i10, C10503a c10503a, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C3651d c3651d, Pair[] pairArr) {
        super(i10, f7377i, c10503a);
        this.f7378f = sVMediaLibraryPtr;
        this.f7379g = c3651d;
        this.f7380h = pairArr;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C24914a> interfaceC25929o) {
        ApproveCollaborationCallback approveCollaborationCallback = new ApproveCollaborationCallback(interfaceC25929o, this.f7347d, this.f7346c);
        Pair<String, Boolean>[] pairArr = this.f7380h;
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
        this.f7378f.get().approveCollaboration(this.f7379g.f12459a, stringVectorNative, int64VectorNative, approveCollaborationCallback);
        approveCollaborationCallback.deallocate();
    }
}

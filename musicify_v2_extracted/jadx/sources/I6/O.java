package I6;

import C3.RunnableC0987e;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.results.SVMediaError;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O implements G6.k, r2.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f7256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7257b;

    public /* synthetic */ O(Object obj, Object obj2) {
        this.f7256a = obj;
        this.f7257b = obj2;
    }

    @Override // G6.k
    public void b(UpdateLibraryEvent updateLibraryEvent) {
        Ah.b bVar;
        Q q2 = (Q) this.f7256a;
        Xh.c cVar = q2.f7261i;
        if (cVar.q()) {
            cVar.c(updateLibraryEvent);
        }
        if (updateLibraryEvent.a()) {
            SVMediaError sVMediaError = updateLibraryEvent.f37762b;
            Objects.toString(sVMediaError.code());
            Q6.c.a.a(q2.f7258f);
            if (!q2.o() || (bVar = q2.f7272d) == null || bVar.e()) {
                return;
            }
            ((p522zh.o) this.f7257b).onSuccess(sVMediaError);
        }
    }

    @Override // r2.d.a
    public void onCancel() {
        ((p433v5.p) this.f7256a).cancel();
        ((RunnableC0987e) this.f7257b).run();
    }
}

package p171i;

import android.content.Context;
import android.content.Intent;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<I, O> {

    /* JADX INFO: renamed from: i.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0701a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Serializable f59382a;

        public C0701a(Serializable serializable) {
            this.f59382a = serializable;
        }
    }

    public abstract Intent a(Context context, I i10);

    public C0701a<O> b(Context context, I i10) {
        return null;
    }

    public abstract O c(int i10, Intent intent);
}

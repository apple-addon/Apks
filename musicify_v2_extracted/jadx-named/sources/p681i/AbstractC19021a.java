package p681i;

import android.content.Context;
import android.content.Intent;
import java.io.Serializable;

/* JADX INFO: renamed from: i.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19021a<I, O> {

    /* JADX INFO: renamed from: i.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public final Serializable f60944a;

        public a(Serializable serializable) {
            this.f60944a = serializable;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Intent mo12220a(Context context, I i10);

    /* JADX INFO: renamed from: b */
    public a<O> mo25248b(Context context, I i10) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public abstract O mo12221c(int i10, Intent intent);
}

package Tf;

import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tf.c.m f21500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f21501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21502c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f21503a;

        public a(String str) {
            this.f21503a = str;
        }

        @Override // Tf.q.c
        public final Iterator a(q qVar, CharSequence charSequence) {
            return new p(this, qVar, charSequence);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b extends Tf.b<String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CharSequence f21504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Tf.c.m f21505d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21506e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f21507f;

        public b(q qVar, CharSequence charSequence) {
            this.f21470a = Tf.b.EnumC0224b.NOT_READY;
            this.f21506e = 0;
            this.f21505d = qVar.f21500a;
            this.f21507f = qVar.f21502c;
            this.f21504c = charSequence;
        }

        public abstract int a(int i10);

        public abstract int b(int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        Iterator<String> a(q qVar, CharSequence charSequence);
    }

    public q(c cVar) {
        Tf.c.m mVar = Tf.c.m.f21485b;
        this.f21501b = cVar;
        this.f21500a = mVar;
        this.f21502c = Log.LOG_LEVEL_OFF;
    }

    public static q a(String str) {
        F3.m.m("The separator may not be the empty string.", str.length() != 0);
        return str.length() == 1 ? new q(new o(new Tf.c.f(str.charAt(0)))) : new q(new a(str));
    }

    public final List<String> b(CharSequence charSequence) {
        charSequence.getClass();
        Iterator<String> itA = this.f21501b.a(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            Tf.b bVar = (Tf.b) itA;
            if (!bVar.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) bVar.next());
        }
    }
}

package p413Tf;

import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p112F3.C1255m;

/* JADX INFO: renamed from: Tf.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6475q {

    /* JADX INFO: renamed from: a */
    public final AbstractC6461c.m f21766a;

    /* JADX INFO: renamed from: b */
    public final c f21767b;

    /* JADX INFO: renamed from: c */
    public final int f21768c;

    /* JADX INFO: renamed from: Tf.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f21769a;

        public a(String str) {
            this.f21769a = str;
        }

        @Override // p413Tf.C6475q.c
        /* JADX INFO: renamed from: a */
        public final Iterator mo8702a(C6475q c6475q, CharSequence charSequence) {
            return new C6474p(this, c6475q, charSequence);
        }
    }

    /* JADX INFO: renamed from: Tf.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b extends AbstractC6460b<String> {

        /* JADX INFO: renamed from: c */
        public final CharSequence f21770c;

        /* JADX INFO: renamed from: d */
        public final AbstractC6461c.m f21771d;

        /* JADX INFO: renamed from: e */
        public int f21772e;

        /* JADX INFO: renamed from: f */
        public int f21773f;

        public b(C6475q c6475q, CharSequence charSequence) {
            this.f21736a = AbstractC6460b.b.NOT_READY;
            this.f21772e = 0;
            this.f21771d = c6475q.f21766a;
            this.f21773f = c6475q.f21768c;
            this.f21770c = charSequence;
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo8700a(int i10);

        /* JADX INFO: renamed from: b */
        public abstract int mo8701b(int i10);
    }

    /* JADX INFO: renamed from: Tf.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        Iterator<String> mo8702a(C6475q c6475q, CharSequence charSequence);
    }

    public C6475q(c cVar) {
        AbstractC6461c.m mVar = AbstractC6461c.m.f21751b;
        this.f21767b = cVar;
        this.f21766a = mVar;
        this.f21768c = Log.LOG_LEVEL_OFF;
    }

    /* JADX INFO: renamed from: a */
    public static C6475q m8703a(String str) {
        C1255m.m2199m("The separator may not be the empty string.", str.length() != 0);
        return str.length() == 1 ? new C6475q(new C6473o(new AbstractC6461c.f(str.charAt(0)))) : new C6475q(new a(str));
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m8704b(CharSequence charSequence) {
        charSequence.getClass();
        Iterator<String> itMo8702a = this.f21767b.mo8702a(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            AbstractC6460b abstractC6460b = (AbstractC6460b) itMo8702a;
            if (!abstractC6460b.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) abstractC6460b.next());
        }
    }
}

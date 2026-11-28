package p318P3;

import com.google.android.exoplayer2.util.MimeTypes;
import de.AbstractC18125f;
import p000A.C0001b;
import p706j4.C19301b;
import p727k4.C19674b;
import p760m4.C20573a;
import p773n4.C20742g;
import p811p4.C21512c;
import p987z3.C25739r;

/* JADX INFO: renamed from: P3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4577a {

    /* JADX INFO: renamed from: a */
    public static final a f15473a = new a();

    /* JADX INFO: renamed from: P3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC4577a {
        /* JADX INFO: renamed from: a */
        public final AbstractC18125f m6885a(C25739r c25739r) {
            String str = c25739r.f88847o;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new C19301b(19);
                    case "application/x-icy":
                        return new C20573a();
                    case "application/id3":
                        return new C20742g(null);
                    case "application/x-emsg":
                        return new C19674b(19);
                    case "application/x-scte35":
                        return new C21512c();
                }
            }
            throw new IllegalArgumentException(C0001b.m5e("Attempted to create decoder for unsupported MIME type: ", str));
        }

        /* JADX INFO: renamed from: b */
        public final boolean m6886b(C25739r c25739r) {
            String str = c25739r.f88847o;
            return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || MimeTypes.APPLICATION_ICY.equals(str) || "application/vnd.dvb.ait".equals(str);
        }
    }
}

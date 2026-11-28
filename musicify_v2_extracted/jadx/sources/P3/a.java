package P3;

import com.google.android.exoplayer2.util.MimeTypes;
import p082de.AbstractC4927f;
import p274n4.g;
import p315p4.c;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0160a f15284a = new C0160a();

    /* JADX INFO: renamed from: P3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0160a implements a {
        public final AbstractC4927f a(r rVar) {
            String str = rVar.f86915o;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new p196j4.b(19);
                    case "application/x-icy":
                        return new p255m4.a();
                    case "application/id3":
                        return new g(null);
                    case "application/x-emsg":
                        return new p217k4.b(19);
                    case "application/x-scte35":
                        return new c();
                }
            }
            throw new IllegalArgumentException(A.b.e("Attempted to create decoder for unsupported MIME type: ", str));
        }

        public final boolean b(r rVar) {
            String str = rVar.f86915o;
            return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || MimeTypes.APPLICATION_ICY.equals(str) || "application/vnd.dvb.ait".equals(str);
        }
    }
}

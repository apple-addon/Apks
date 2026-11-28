package p483X5;

import ai.C8535l;
import ai.C8543t;
import android.content.Context;
import gi.AbstractC18775c;
import p067D1.C0767v;
import p688i6.C19098c;
import p688i6.C19102g;
import p775n6.C20757f;
import p775n6.C20761j;

/* JADX INFO: renamed from: X5.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC7668g {

    /* JADX INFO: renamed from: X5.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f26152a;

        /* JADX INFO: renamed from: b */
        public final C19098c f26153b = C20757f.f67395a;

        /* JADX INFO: renamed from: c */
        public C8543t f26154c = null;

        /* JADX INFO: renamed from: d */
        public C7663b f26155d = null;

        /* JADX INFO: renamed from: e */
        public final C20761j f26156e = new C20761j();

        /* JADX INFO: renamed from: f */
        public C0767v f26157f = null;

        public a(Context context) {
            this.f26152a = context.getApplicationContext();
        }

        /* JADX INFO: renamed from: a */
        public final C7675n m10206a() {
            C8543t c8543tM11031b = C8535l.m11031b(new C7665d(this));
            C8543t c8543tM11031b2 = C8535l.m11031b(new C7666e(this));
            C8543t c8543tM11031b3 = this.f26154c;
            if (c8543tM11031b3 == null) {
                c8543tM11031b3 = C8535l.m11031b(C7667f.f26151a);
            }
            C8543t c8543t = c8543tM11031b3;
            C7663b c7663b = this.f26155d;
            if (c7663b == null) {
                c7663b = new C7663b();
            }
            return new C7675n(this.f26152a, this.f26153b, c8543tM11031b, c8543tM11031b2, c8543t, c7663b, this.f26156e, this.f26157f);
        }
    }

    /* JADX INFO: renamed from: a */
    C19098c mo10204a();

    /* JADX INFO: renamed from: b */
    Object mo10205b(C19102g c19102g, AbstractC18775c abstractC18775c);
}

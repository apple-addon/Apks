package androidx.work;

import android.net.Network;
import android.net.Uri;
import androidx.work.impl.utils.C9577u;
import androidx.work.impl.utils.C9579w;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import p258M5.C3628g;
import p292Nj.AbstractC4044C;
import p443V5.C7046c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a */
    public UUID f34556a;

    /* JADX INFO: renamed from: b */
    public C9553b f34557b;

    /* JADX INFO: renamed from: c */
    public HashSet f34558c;

    /* JADX INFO: renamed from: d */
    public C9551a f34559d;

    /* JADX INFO: renamed from: e */
    public int f34560e;

    /* JADX INFO: renamed from: f */
    public ExecutorService f34561f;

    /* JADX INFO: renamed from: g */
    public AbstractC4044C f34562g;

    /* JADX INFO: renamed from: h */
    public C7046c f34563h;

    /* JADX INFO: renamed from: i */
    public C3628g f34564i;

    /* JADX INFO: renamed from: j */
    public C9579w f34565j;

    /* JADX INFO: renamed from: k */
    public C9577u f34566k;

    /* JADX INFO: renamed from: androidx.work.WorkerParameters$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9551a {

        /* JADX INFO: renamed from: a */
        public List<String> f34567a;

        /* JADX INFO: renamed from: b */
        public List<Uri> f34568b;

        /* JADX INFO: renamed from: c */
        public Network f34569c;

        public C9551a() {
            List list = Collections.EMPTY_LIST;
            this.f34567a = list;
            this.f34568b = list;
        }
    }

    public WorkerParameters() {
        throw null;
    }
}

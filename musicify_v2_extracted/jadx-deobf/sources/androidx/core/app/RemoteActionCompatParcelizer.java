package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import p946x5.AbstractC24911b;
import p946x5.InterfaceC24913d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC24911b abstractC24911b) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC24913d interfaceC24913dM31093m = remoteActionCompat.f30929a;
        if (abstractC24911b.mo31088h(1)) {
            interfaceC24913dM31093m = abstractC24911b.m31093m();
        }
        remoteActionCompat.f30929a = (IconCompat) interfaceC24913dM31093m;
        CharSequence charSequenceMo31087g = remoteActionCompat.f30930b;
        if (abstractC24911b.mo31088h(2)) {
            charSequenceMo31087g = abstractC24911b.mo31087g();
        }
        remoteActionCompat.f30930b = charSequenceMo31087g;
        CharSequence charSequenceMo31087g2 = remoteActionCompat.f30931c;
        if (abstractC24911b.mo31088h(3)) {
            charSequenceMo31087g2 = abstractC24911b.mo31087g();
        }
        remoteActionCompat.f30931c = charSequenceMo31087g2;
        Parcelable parcelableMo31091k = remoteActionCompat.f30932d;
        if (abstractC24911b.mo31088h(4)) {
            parcelableMo31091k = abstractC24911b.mo31091k();
        }
        remoteActionCompat.f30932d = (PendingIntent) parcelableMo31091k;
        boolean zMo31085e = remoteActionCompat.f30933e;
        if (abstractC24911b.mo31088h(5)) {
            zMo31085e = abstractC24911b.mo31085e();
        }
        remoteActionCompat.f30933e = zMo31085e;
        boolean zMo31085e2 = remoteActionCompat.f30934f;
        if (abstractC24911b.mo31088h(6)) {
            zMo31085e2 = abstractC24911b.mo31085e();
        }
        remoteActionCompat.f30934f = zMo31085e2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC24911b abstractC24911b) {
        abstractC24911b.getClass();
        IconCompat iconCompat = remoteActionCompat.f30929a;
        abstractC24911b.mo31094n(1);
        abstractC24911b.m31102v(iconCompat);
        CharSequence charSequence = remoteActionCompat.f30930b;
        abstractC24911b.mo31094n(2);
        abstractC24911b.mo31097q(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f30931c;
        abstractC24911b.mo31094n(3);
        abstractC24911b.mo31097q(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f30932d;
        abstractC24911b.mo31094n(4);
        abstractC24911b.mo31100t(pendingIntent);
        boolean z10 = remoteActionCompat.f30933e;
        abstractC24911b.mo31094n(5);
        abstractC24911b.mo31095o(z10);
        boolean z11 = remoteActionCompat.f30934f;
        abstractC24911b.mo31094n(6);
        abstractC24911b.mo31095o(z11);
    }
}

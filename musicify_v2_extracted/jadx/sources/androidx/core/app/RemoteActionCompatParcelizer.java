package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import p471x5.b;
import p471x5.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(b bVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        d dVarM = remoteActionCompat.f30477a;
        if (bVar.h(1)) {
            dVarM = bVar.m();
        }
        remoteActionCompat.f30477a = (IconCompat) dVarM;
        CharSequence charSequenceG = remoteActionCompat.f30478b;
        if (bVar.h(2)) {
            charSequenceG = bVar.g();
        }
        remoteActionCompat.f30478b = charSequenceG;
        CharSequence charSequenceG2 = remoteActionCompat.f30479c;
        if (bVar.h(3)) {
            charSequenceG2 = bVar.g();
        }
        remoteActionCompat.f30479c = charSequenceG2;
        Parcelable parcelableK = remoteActionCompat.f30480d;
        if (bVar.h(4)) {
            parcelableK = bVar.k();
        }
        remoteActionCompat.f30480d = (PendingIntent) parcelableK;
        boolean zE = remoteActionCompat.f30481e;
        if (bVar.h(5)) {
            zE = bVar.e();
        }
        remoteActionCompat.f30481e = zE;
        boolean zE2 = remoteActionCompat.f30482f;
        if (bVar.h(6)) {
            zE2 = bVar.e();
        }
        remoteActionCompat.f30482f = zE2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, b bVar) {
        bVar.getClass();
        IconCompat iconCompat = remoteActionCompat.f30477a;
        bVar.n(1);
        bVar.v(iconCompat);
        CharSequence charSequence = remoteActionCompat.f30478b;
        bVar.n(2);
        bVar.q(charSequence);
        CharSequence charSequence2 = remoteActionCompat.f30479c;
        bVar.n(3);
        bVar.q(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f30480d;
        bVar.n(4);
        bVar.t(pendingIntent);
        boolean z10 = remoteActionCompat.f30481e;
        bVar.n(5);
        bVar.o(z10);
        boolean z11 = remoteActionCompat.f30482f;
        bVar.n(6);
        bVar.o(z11);
    }
}

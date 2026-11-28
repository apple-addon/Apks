package p582ce;

import android.os.Parcel;
import android.os.RemoteException;
import be.C9969Q;
import be.C9992h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.cast.BinderC16555I;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16863s2;
import ge.C18730K;
import ge.C18740j;
import ke.C19922c;
import p168Hi.C1987K;
import p296O2.C4315j;
import p452Ve.C7202l;
import p503Y5.C7922e;
import p750le.AbstractC20376p;
import p750le.InterfaceC20374n;

/* JADX INFO: renamed from: ce.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC10323p extends BinderC16555I {
    @Override // com.google.android.gms.internal.cast.BinderC16555I
    /* JADX INFO: renamed from: s */
    public final boolean mo14776s(int i10, Parcel parcel, Parcel parcel2) throws RemoteException {
        if (i10 == 1) {
            final String string = parcel.readString();
            final String string2 = parcel.readString();
            C16717c0.m20497d(parcel);
            BinderC10305V binderC10305V = (BinderC10305V) this;
            C10312e c10312e = binderC10305V.f37795f;
            C9969Q c9969q = c10312e.f37845i;
            if (c9969q != null && c9969q.m14223j()) {
                final C9969Q c9969q2 = c10312e.f37845i;
                c9969q2.getClass();
                AbstractC20376p.a aVarM26842a = AbstractC20376p.m26842a();
                aVarM26842a.f66090a = new InterfaceC20374n() { // from class: be.E
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p750le.InterfaceC20374n
                    public final void accept(Object obj, Object obj2) throws RemoteException {
                        C7202l c7202l = (C7202l) obj2;
                        C9969Q c9969q3 = c9969q2;
                        c9969q3.m14222i();
                        C18740j c18740j = (C18740j) ((C18730K) obj).m27411z();
                        C19922c c19922cM20649a = C16863s2.m20649a();
                        Parcel parcelM20487s = c18740j.m20487s();
                        parcelM20487s.writeString(string);
                        parcelM20487s.writeString(string2);
                        int i11 = C16717c0.f54529a;
                        parcelM20487s.writeInt(0);
                        C16717c0.m20495b(parcelM20487s, c19922cM20649a);
                        c18740j.m20485M3(parcelM20487s, 14);
                        synchronized (c9969q3.f36501s) {
                            try {
                                if (c9969q3.f36498p != null) {
                                    c9969q3.m14224k(2477);
                                }
                                c9969q3.f36498p = c7202l;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                };
                aVarM26842a.f66093d = 8407;
                c9969q2.m26404d(1, aVarM26842a.m26843a()).mo9662b(new C7922e(binderC10305V));
            }
            parcel2.writeNoException();
            return true;
        }
        if (i10 == 2) {
            final String string3 = parcel.readString();
            final C9992h c9992h = (C9992h) C16717c0.m20494a(parcel, C9992h.CREATOR);
            C16717c0.m20497d(parcel);
            BinderC10305V binderC10305V2 = (BinderC10305V) this;
            C10312e c10312e2 = binderC10305V2.f37795f;
            C9969Q c9969q3 = c10312e2.f37845i;
            if (c9969q3 != null && c9969q3.m14223j()) {
                final C9969Q c9969q4 = c10312e2.f37845i;
                c9969q4.getClass();
                AbstractC20376p.a aVarM26842a2 = AbstractC20376p.m26842a();
                aVarM26842a2.f66090a = new InterfaceC20374n() { // from class: be.D
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p750le.InterfaceC20374n
                    public final void accept(Object obj, Object obj2) throws RemoteException {
                        C7202l c7202l = (C7202l) obj2;
                        C9969Q c9969q5 = c9969q4;
                        c9969q5.m14222i();
                        C18740j c18740j = (C18740j) ((C18730K) obj).m27411z();
                        C19922c c19922cM20649a = C16863s2.m20649a();
                        Parcel parcelM20487s = c18740j.m20487s();
                        parcelM20487s.writeString(string3);
                        C16717c0.m20495b(parcelM20487s, c9992h);
                        C16717c0.m20495b(parcelM20487s, c19922cM20649a);
                        c18740j.m20485M3(parcelM20487s, 13);
                        synchronized (c9969q5.f36501s) {
                            try {
                                if (c9969q5.f36498p != null) {
                                    c9969q5.m14224k(2477);
                                }
                                c9969q5.f36498p = c7202l;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                };
                aVarM26842a2.f66093d = 8406;
                c9969q4.m26404d(1, aVarM26842a2.m26843a()).mo9662b(new C1987K(binderC10305V2, 1));
            }
            parcel2.writeNoException();
            return true;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    return false;
                }
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            }
            int i11 = parcel.readInt();
            C16717c0.m20497d(parcel);
            ((BinderC10305V) this).f37795f.m14798p(i11);
            parcel2.writeNoException();
            return true;
        }
        final String string4 = parcel.readString();
        C16717c0.m20497d(parcel);
        C10312e c10312e3 = ((BinderC10305V) this).f37795f;
        C9969Q c9969q5 = c10312e3.f37845i;
        if (c9969q5 != null && c9969q5.m14223j()) {
            final C9969Q c9969q6 = c10312e3.f37845i;
            c9969q6.getClass();
            AbstractC20376p.a aVarM26842a3 = AbstractC20376p.m26842a();
            aVarM26842a3.f66090a = new InterfaceC20374n() { // from class: be.F
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p750le.InterfaceC20374n
                public final void accept(Object obj, Object obj2) throws RemoteException {
                    C7202l c7202l = (C7202l) obj2;
                    C9969Q c9969q7 = c9969q6;
                    String str = string4;
                    c9969q7.m14222i();
                    C18740j c18740j = (C18740j) ((C18730K) obj).m27411z();
                    C19922c c19922cM20649a = C16863s2.m20649a();
                    Parcel parcelM20487s = c18740j.m20487s();
                    parcelM20487s.writeString(str);
                    C16717c0.m20495b(parcelM20487s, c19922cM20649a);
                    c18740j.m20485M3(parcelM20487s, 5);
                    synchronized (c9969q7.f36502t) {
                        try {
                            if (c9969q7.f36499q != null) {
                                c7202l.m9685a(C4315j.m6552g(new Status(2001, null, null, null)));
                            } else {
                                c9969q7.f36499q = c7202l;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            };
            aVarM26842a3.f66093d = 8409;
            c9969q6.m26404d(1, aVarM26842a3.m26843a());
        }
        parcel2.writeNoException();
        return true;
    }
}

package com.apple.android.music.icloud2.model;

import F9.i;
import F9.j;
import J3.B;
import J3.C;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.Y;
import Qj.C1822a0;
import Qj.InterfaceC1832g;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.icloud2.model.AddNewMemberViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.x;
import p202ja.E0;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 :2\u00020\u0001:\u0003;<=B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0!¢\u0006\u0004\b$\u0010%R\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001d0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0.8\u0006¢\u0006\f\n\u0004\b\u001e\u0010/\u001a\u0004\b0\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R$\u00108\u001a\u00020\f2\u0006\u00107\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b9\u0010\u000e¨\u0006>"}, d2 = {"Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "term", "", "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$b;", "queryContacts", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shouldRequestContactsPermission", "()Z", "", "onSearchFieldFocused", "()V", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "loadRestrictionState", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V", "loadRemainingMemberSlots", "isGranted", "setContactsPermission", "(Z)V", "hasContactsPermission", "search", "(Ljava/lang/String;)V", "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;", "state", "Lkotlin/Function1;", "onContactClick", "Lkotlin/Function0;", "onCreateChildAccountClick", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;Loi/l;Loi/a;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "_state", "LQj/j0;", "LQj/x0;", "LQj/x0;", "getState", "()LQj/x0;", "LNj/r0;", "searchJob", "LNj/r0;", "hasRequestedContactsPermission", "Z", "value", "needsSearchFieldFocus", "getNeedsSearchFieldFocus", "Companion", "b", "c", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddNewMemberViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final int MAX_FAMILY_SIZE = 6;
    private static final long SEARCH_DEBOUNCE_MS = 250;
    private static final String SELECTION = "data1 LIKE ?";
    private static final String TAG = "AddNewMemberViewModel";
    private final j0<c> _state;
    private boolean hasRequestedContactsPermission;
    private boolean needsSearchFieldFocus;
    private InterfaceC1721r0 searchJob;
    private final E0 settingsManager;
    private final x0<c> state;
    private static final String[] PROJECTION = {"_id", "lookup", "display_name", "data1", "photo_uri"};

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f43465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f43466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f43467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f43468d;

        public b(long j10, String str, String str2, String str3) {
            this.f43465a = j10;
            this.f43466b = str;
            this.f43467c = str2;
            this.f43468d = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f43465a == bVar.f43465a && l.c(this.f43466b, bVar.f43466b) && l.c(this.f43467c, bVar.f43467c) && l.c(this.f43468d, bVar.f43468d);
        }

        public final int hashCode() {
            int iA = C.a(C.a(Long.hashCode(this.f43465a) * 31, 31, this.f43466b), 31, this.f43467c);
            String str = this.f43468d;
            return iA + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Contact(id=");
            sb2.append(this.f43465a);
            sb2.append(", name=");
            sb2.append(this.f43466b);
            sb2.append(", email=");
            sb2.append(this.f43467c);
            sb2.append(", photoUri=");
            return B.a(sb2, this.f43468d, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f43469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<b> f43470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f43471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f43472d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f43473e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Boolean f43474f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Integer f43475g;

        public c() {
            this(0);
        }

        public static c a(c cVar, String str, List list, boolean z10, boolean z11, Boolean bool, Integer num, int i10) {
            if ((i10 & 1) != 0) {
                str = cVar.f43469a;
            }
            String searchTerm = str;
            if ((i10 & 2) != 0) {
                list = cVar.f43470b;
            }
            List contacts = list;
            if ((i10 & 4) != 0) {
                z10 = cVar.f43471c;
            }
            boolean z12 = z10;
            if ((i10 & 8) != 0) {
                z11 = cVar.f43472d;
            }
            boolean z13 = z11;
            boolean z14 = (i10 & 16) != 0 ? cVar.f43473e : true;
            if ((i10 & 32) != 0) {
                bool = cVar.f43474f;
            }
            Boolean bool2 = bool;
            if ((i10 & 64) != 0) {
                num = cVar.f43475g;
            }
            cVar.getClass();
            l.g(searchTerm, "searchTerm");
            l.g(contacts, "contacts");
            return new c(searchTerm, contacts, z12, z13, z14, bool2, num);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return l.c(this.f43469a, cVar.f43469a) && l.c(this.f43470b, cVar.f43470b) && this.f43471c == cVar.f43471c && this.f43472d == cVar.f43472d && this.f43473e == cVar.f43473e && l.c(this.f43474f, cVar.f43474f) && l.c(this.f43475g, cVar.f43475g);
        }

        public final int hashCode() {
            int iB = j.b(j.b(j.b(i.d(this.f43469a.hashCode() * 31, 31, this.f43470b), 31, this.f43471c), 31, this.f43472d), 31, this.f43473e);
            Boolean bool = this.f43474f;
            int iHashCode = (iB + (bool == null ? 0 : bool.hashCode())) * 31;
            Integer num = this.f43475g;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public final String toString() {
            return "ContactsUiState(searchTerm=" + this.f43469a + ", contacts=" + this.f43470b + ", hasContactsPermission=" + this.f43471c + ", isSearching=" + this.f43472d + ", isContactsPermissionResolved=" + this.f43473e + ", isRestrictedAccount=" + this.f43474f + ", remainingMemberSlots=" + this.f43475g + ")";
        }

        public c(String str, List<b> list, boolean z10, boolean z11, boolean z12, Boolean bool, Integer num) {
            this.f43469a = str;
            this.f43470b = list;
            this.f43471c = z10;
            this.f43472d = z11;
            this.f43473e = z12;
            this.f43474f = bool;
            this.f43475g = num;
        }

        public /* synthetic */ c(int i10) {
            this("", x.f36258a, false, false, false, null, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.AddNewMemberViewModel$loadRemainingMemberSlots$1", f = "AddNewMemberViewModel.kt", l = {BR.heroBGColor}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f43477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AddNewMemberViewModel f43478c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(FamilyViewModel familyViewModel, AddNewMemberViewModel addNewMemberViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f43477b = familyViewModel;
            this.f43478c = addNewMemberViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f43477b, this.f43478c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43476a;
            if (i10 == 0) {
                r.b(obj);
                C1822a0 c1822a0 = new C1822a0(this.f43477b.getFamilyMemberDetailsFlow());
                this.f43476a = 1;
                obj = Q0.v(c1822a0, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            FamilyMemberDetailsResponse familyMemberDetailsResponse = (FamilyMemberDetailsResponse) obj;
            List familyMembers = familyMemberDetailsResponse.getFamilyMembers();
            List<InvitationsFromFamily> list = x.f36258a;
            if (familyMembers == null) {
                familyMembers = list;
            }
            int size = familyMembers.size();
            List<InvitationsFromFamily> familyInvitations = familyMemberDetailsResponse.getFamilyInvitations();
            if (familyInvitations != null) {
                list = familyInvitations;
            }
            int size2 = 6 - (list.size() + size);
            if (size2 < 0) {
                size2 = 0;
            }
            String unused = AddNewMemberViewModel.TAG;
            j0 j0Var = this.f43478c._state;
            do {
                value = j0Var.getValue();
            } while (!j0Var.compareAndSet(value, c.a((c) value, null, null, false, false, null, new Integer(size2), 63)));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.AddNewMemberViewModel$loadRestrictionState$1", f = "AddNewMemberViewModel.kt", l = {BR.footerAction}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FamilyViewModel f43480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AddNewMemberViewModel f43481c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(FamilyViewModel familyViewModel, AddNewMemberViewModel addNewMemberViewModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f43480b = familyViewModel;
            this.f43481c = addNewMemberViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f43480b, this.f43481c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f43479a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1832g<Boolean> interfaceC1832gIsRestrictedAccountFlow = this.f43480b.isRestrictedAccountFlow();
                this.f43479a = 1;
                obj = Q0.v(interfaceC1832gIsRestrictedAccountFlow, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Boolean bool = (Boolean) obj;
            j0 j0Var = this.f43481c._state;
            do {
                value = j0Var.getValue();
            } while (!j0Var.compareAndSet(value, c.a((c) value, null, null, false, false, bool, null, 95)));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.AddNewMemberViewModel$queryContacts$2", f = "AddNewMemberViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<G, Continuation<? super List<? extends b>>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f43483b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f43483b = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddNewMemberViewModel.this.new f(this.f43483b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super List<? extends b>> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            p064ci.b bVarD;
            x xVar = x.f36258a;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            AddNewMemberViewModel addNewMemberViewModel = AddNewMemberViewModel.this;
            ContentResolver contentResolver = addNewMemberViewModel.getApplication().getApplicationContext().getContentResolver();
            try {
                Cursor cursorQuery = contentResolver.query(ContactsContract.CommonDataKinds.Email.CONTENT_URI, AddNewMemberViewModel.PROJECTION, AddNewMemberViewModel.SELECTION, new String[]{"%" + this.f43483b + "%"}, null);
                if (cursorQuery != null) {
                    try {
                        p064ci.b bVarI = Bd.c.i();
                        int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_id");
                        int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("display_name");
                        int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("data1");
                        int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("photo_uri");
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(columnIndexOrThrow3);
                            if (string != null && linkedHashSet.add(string)) {
                                long j10 = cursorQuery.getLong(columnIndexOrThrow);
                                String string2 = cursorQuery.getString(columnIndexOrThrow2);
                                if (string2 == null) {
                                    string2 = "";
                                }
                                bVarI.add(new b(j10, string2, string, cursorQuery.getString(columnIndexOrThrow4)));
                            }
                        }
                        bVarD = Bd.c.d(bVarI);
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            Bd.c.g(cursorQuery, th2);
                            throw th3;
                        }
                    }
                } else {
                    bVarD = null;
                }
                return bVarD == null ? xVar : bVarD;
            } catch (SecurityException unused) {
                String unused2 = AddNewMemberViewModel.TAG;
                j0 j0Var = addNewMemberViewModel._state;
                do {
                    value = j0Var.getValue();
                } while (!j0Var.compareAndSet(value, c.a((c) value, null, null, false, false, null, null, BR.elapsedTimeFormatted)));
            } catch (Exception unused3) {
                String unused4 = AddNewMemberViewModel.TAG;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.model.AddNewMemberViewModel$search$2", f = "AddNewMemberViewModel.kt", l = {BR.isCollaborative, BR.isDarkArtwork}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43484a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f43486c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f43486c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddNewMemberViewModel.this.new g(this.f43486c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r12 == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f43484a
                com.apple.android.music.icloud2.model.AddNewMemberViewModel r2 = com.apple.android.music.icloud2.model.AddNewMemberViewModel.this
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r12)
                goto L37
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                p020ai.r.b(r12)
                goto L2c
            L1e:
                p020ai.r.b(r12)
                r11.f43484a = r4
                r4 = 250(0xfa, double:1.235E-321)
                java.lang.Object r12 = Nj.S.b(r4, r11)
                if (r12 != r0) goto L2c
                goto L36
            L2c:
                r11.f43484a = r3
                java.lang.String r12 = r11.f43486c
                java.lang.Object r12 = com.apple.android.music.icloud2.model.AddNewMemberViewModel.access$queryContacts(r2, r12, r11)
                if (r12 != r0) goto L37
            L36:
                return r0
            L37:
                r5 = r12
                java.util.List r5 = (java.util.List) r5
                Qj.j0 r11 = com.apple.android.music.icloud2.model.AddNewMemberViewModel.access$get_state$p(r2)
            L3e:
                java.lang.Object r12 = r11.getValue()
                r3 = r12
                com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r3 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.c) r3
                r8 = 0
                r9 = 0
                r4 = 0
                r6 = 0
                r7 = 0
                r10 = 117(0x75, float:1.64E-43)
                com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r0 = com.apple.android.music.icloud2.model.AddNewMemberViewModel.c.a(r3, r4, r5, r6, r7, r8, r9, r10)
                boolean r12 = r11.compareAndSet(r12, r0)
                if (r12 == 0) goto L3e
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.icloud2.model.AddNewMemberViewModel.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddNewMemberViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        y0 y0VarA = z0.a(new c(0));
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
        this.needsSearchFieldFocus = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$6$lambda$5(p308oi.l lVar, b bVar) {
        lVar.invoke(bVar);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryContacts(String str, Continuation<? super List<b>> continuation) {
        Xj.c cVar = Y.f13596a;
        return C1699g.f(Xj.b.f26480b, new f(str, null), continuation);
    }

    public final boolean getNeedsSearchFieldFocus() {
        return this.needsSearchFieldFocus;
    }

    public final List<com.apple.android.music.settings2.model.b> getPreferenceItems(c state, final p308oi.l<? super b, Unit> onContactClick, p308oi.a<Unit> onCreateChildAccountClick) {
        l.g(state, "state");
        l.g(onContactClick, "onContactClick");
        l.g(onCreateChildAccountClick, "onCreateChildAccountClick");
        Context applicationContext = getApplication().getApplicationContext();
        int length = state.f43469a.length();
        x xVar = x.f36258a;
        if (length != 0) {
            List<b> list = state.f43470b;
            if (!list.isEmpty()) {
                List<b> list2 = list;
                ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
                for (final b bVar : list2) {
                    String str = bVar.f43466b;
                    int length2 = str.length();
                    String str2 = bVar.f43467c;
                    String str3 = length2 == 0 ? str2 : str;
                    String str4 = bVar.f43466b;
                    String str5 = str4.length() > 0 ? str2 : null;
                    if (str4.length() != 0) {
                        str2 = str4;
                    }
                    arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.a(str3, str5, p055c9.c.b(str2), bVar.f43468d, null, new p308oi.a() { // from class: c9.a
                        @Override // p308oi.a
                        public final Object invoke() {
                            return AddNewMemberViewModel.getPreferenceItems$lambda$6$lambda$5(onContactClick, bVar);
                        }
                    }, 714));
                }
                return Bd.c.l(new com.apple.android.music.settings2.model.b.a(null, arrayList, null, 59));
            }
        } else if (l.c(state.f43474f, Boolean.FALSE)) {
            String string = applicationContext.getString(R.string.settings_family_create_child_appleid_button_subtitle);
            String string2 = applicationContext.getString(R.string.settings_family_create_child_appleid_button);
            l.f(string2, "getString(...)");
            return Bd.c.l(new com.apple.android.music.settings2.model.b.a(null, Bd.c.l(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(string2, null, false, null, null, onCreateChildAccountClick, 382)), string, 51));
        }
        return xVar;
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final x0<c> getState() {
        return this.state;
    }

    public final boolean hasContactsPermission() {
        return p235l2.a.a(getApplication().getApplicationContext(), "android.permission.READ_CONTACTS") == 0;
    }

    public final void loadRemainingMemberSlots(FamilyViewModel familyViewModel) {
        l.g(familyViewModel, "familyViewModel");
        if (this._state.getValue().f43475g != null) {
            return;
        }
        C1699g.c(c0.a(this), null, null, new d(familyViewModel, this, null), 3);
    }

    public final void loadRestrictionState(FamilyViewModel familyViewModel) {
        l.g(familyViewModel, "familyViewModel");
        if (this._state.getValue().f43474f != null) {
            return;
        }
        C1699g.c(c0.a(this), null, null, new e(familyViewModel, this, null), 3);
    }

    public final void onSearchFieldFocused() {
        this.needsSearchFieldFocus = false;
    }

    public final void search(String term) {
        String str;
        l.g(term, "term");
        InterfaceC1721r0 interfaceC1721r0 = this.searchJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        boolean z10 = term.length() > 0 && this._state.getValue().f43471c;
        j0<c> j0Var = this._state;
        while (true) {
            c value = j0Var.getValue();
            c cVar = value;
            str = term;
            if (j0Var.compareAndSet(value, c.a(cVar, str, z10 ? cVar.f43470b : x.f36258a, false, z10, null, null, BR.displayTextTitle))) {
                break;
            } else {
                term = str;
            }
        }
        if (z10) {
            this.searchJob = C1699g.c(c0.a(this), null, null, new g(str, null), 3);
        }
    }

    public final void setContactsPermission(boolean isGranted) {
        boolean z10;
        j0<c> j0Var = this._state;
        while (true) {
            c value = j0Var.getValue();
            z10 = isGranted;
            if (j0Var.compareAndSet(value, c.a(value, null, null, z10, false, null, null, 107))) {
                break;
            } else {
                isGranted = z10;
            }
        }
        if (z10) {
            search(this._state.getValue().f43469a);
        }
    }

    public final boolean shouldRequestContactsPermission() {
        if (this.hasRequestedContactsPermission) {
            return false;
        }
        this.hasRequestedContactsPermission = true;
        return true;
    }
}

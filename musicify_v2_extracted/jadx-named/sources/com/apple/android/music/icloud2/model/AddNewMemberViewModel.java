package com.apple.android.music.icloud2.model;

import ai.C8541r;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.ContactsContract;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10077p;
import bi.C10085x;
import ci.C10359b;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.icloud2.model.AddNewMemberViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.AbstractC15100b;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p118F9.C1363i;
import p118F9.C1364j;
import p195J3.C2446B;
import p195J3.C2448C;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4853a0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p580c9.C10162c;
import p712ja.C19374E0;
import p742l2.C20117a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 :2\u00020\u0001:\u0003;<=B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u000eJ\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0!¢\u0006\u0004\b$\u0010%R\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001d0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0.8\u0006¢\u0006\f\n\u0004\b\u001e\u0010/\u001a\u0004\b0\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R$\u00108\u001a\u00020\f2\u0006\u00107\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b9\u0010\u000e¨\u0006>"}, m26487d2 = {"Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "term", "", "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$b;", "queryContacts", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shouldRequestContactsPermission", "()Z", "", "onSearchFieldFocused", "()V", "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;", "familyViewModel", "loadRestrictionState", "(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V", "loadRemainingMemberSlots", "isGranted", "setContactsPermission", "(Z)V", "hasContactsPermission", "search", "(Ljava/lang/String;)V", "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;", "state", "Lkotlin/Function1;", "onContactClick", "Lkotlin/Function0;", "onCreateChildAccountClick", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;Loi/l;Loi/a;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "_state", "LQj/j0;", "LQj/x0;", "LQj/x0;", "getState", "()LQj/x0;", "LNj/r0;", "searchJob", "LNj/r0;", "hasRequestedContactsPermission", "Z", "value", "needsSearchFieldFocus", "getNeedsSearchFieldFocus", "Companion", "b", "c", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AddNewMemberViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final int MAX_FAMILY_SIZE = 6;
    private static final long SEARCH_DEBOUNCE_MS = 250;
    private static final String SELECTION = "data1 LIKE ?";
    private static final String TAG = "AddNewMemberViewModel";
    private final InterfaceC4871j0<C12531c> _state;
    private boolean hasRequestedContactsPermission;
    private boolean needsSearchFieldFocus;
    private InterfaceC4124r0 searchJob;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<C12531c> state;
    private static final String[] PROJECTION = {"_id", "lookup", "display_name", "data1", "photo_uri"};

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.AddNewMemberViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12530b {

        /* JADX INFO: renamed from: a */
        public final long f44683a;

        /* JADX INFO: renamed from: b */
        public final String f44684b;

        /* JADX INFO: renamed from: c */
        public final String f44685c;

        /* JADX INFO: renamed from: d */
        public final String f44686d;

        public C12530b(long j10, String str, String str2, String str3) {
            this.f44683a = j10;
            this.f44684b = str;
            this.f44685c = str2;
            this.f44686d = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12530b)) {
                return false;
            }
            C12530b c12530b = (C12530b) obj;
            return this.f44683a == c12530b.f44683a && C19981l.m26521c(this.f44684b, c12530b.f44684b) && C19981l.m26521c(this.f44685c, c12530b.f44685c) && C19981l.m26521c(this.f44686d, c12530b.f44686d);
        }

        public final int hashCode() {
            int iM3853a = C2448C.m3853a(C2448C.m3853a(Long.hashCode(this.f44683a) * 31, 31, this.f44684b), 31, this.f44685c);
            String str = this.f44686d;
            return iM3853a + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Contact(id=");
            sb2.append(this.f44683a);
            sb2.append(", name=");
            sb2.append(this.f44684b);
            sb2.append(", email=");
            sb2.append(this.f44685c);
            sb2.append(", photoUri=");
            return C2446B.m3847a(sb2, this.f44686d, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.AddNewMemberViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12531c {

        /* JADX INFO: renamed from: a */
        public final String f44687a;

        /* JADX INFO: renamed from: b */
        public final List<C12530b> f44688b;

        /* JADX INFO: renamed from: c */
        public final boolean f44689c;

        /* JADX INFO: renamed from: d */
        public final boolean f44690d;

        /* JADX INFO: renamed from: e */
        public final boolean f44691e;

        /* JADX INFO: renamed from: f */
        public final Boolean f44692f;

        /* JADX INFO: renamed from: g */
        public final Integer f44693g;

        public C12531c() {
            this(0);
        }

        /* JADX INFO: renamed from: a */
        public static C12531c m16392a(C12531c c12531c, String str, List list, boolean z10, boolean z11, Boolean bool, Integer num, int i10) {
            if ((i10 & 1) != 0) {
                str = c12531c.f44687a;
            }
            String searchTerm = str;
            if ((i10 & 2) != 0) {
                list = c12531c.f44688b;
            }
            List contacts = list;
            if ((i10 & 4) != 0) {
                z10 = c12531c.f44689c;
            }
            boolean z12 = z10;
            if ((i10 & 8) != 0) {
                z11 = c12531c.f44690d;
            }
            boolean z13 = z11;
            boolean z14 = (i10 & 16) != 0 ? c12531c.f44691e : true;
            if ((i10 & 32) != 0) {
                bool = c12531c.f44692f;
            }
            Boolean bool2 = bool;
            if ((i10 & 64) != 0) {
                num = c12531c.f44693g;
            }
            c12531c.getClass();
            C19981l.m26525g(searchTerm, "searchTerm");
            C19981l.m26525g(contacts, "contacts");
            return new C12531c(searchTerm, contacts, z12, z13, z14, bool2, num);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12531c)) {
                return false;
            }
            C12531c c12531c = (C12531c) obj;
            return C19981l.m26521c(this.f44687a, c12531c.f44687a) && C19981l.m26521c(this.f44688b, c12531c.f44688b) && this.f44689c == c12531c.f44689c && this.f44690d == c12531c.f44690d && this.f44691e == c12531c.f44691e && C19981l.m26521c(this.f44692f, c12531c.f44692f) && C19981l.m26521c(this.f44693g, c12531c.f44693g);
        }

        public final int hashCode() {
            int iM2296b = C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1363i.m2293d(this.f44687a.hashCode() * 31, 31, this.f44688b), 31, this.f44689c), 31, this.f44690d), 31, this.f44691e);
            Boolean bool = this.f44692f;
            int iHashCode = (iM2296b + (bool == null ? 0 : bool.hashCode())) * 31;
            Integer num = this.f44693g;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public final String toString() {
            return "ContactsUiState(searchTerm=" + this.f44687a + ", contacts=" + this.f44688b + ", hasContactsPermission=" + this.f44689c + ", isSearching=" + this.f44690d + ", isContactsPermissionResolved=" + this.f44691e + ", isRestrictedAccount=" + this.f44692f + ", remainingMemberSlots=" + this.f44693g + ")";
        }

        public C12531c(String str, List<C12530b> list, boolean z10, boolean z11, boolean z12, Boolean bool, Integer num) {
            this.f44687a = str;
            this.f44688b = list;
            this.f44689c = z10;
            this.f44690d = z11;
            this.f44691e = z12;
            this.f44692f = bool;
            this.f44693g = num;
        }

        public /* synthetic */ C12531c(int i10) {
            this("", C10085x.f36819a, false, false, false, null, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.AddNewMemberViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.AddNewMemberViewModel$loadRemainingMemberSlots$1", m24904f = "AddNewMemberViewModel.kt", m24905l = {C13449BR.heroBGColor}, m24906m = "invokeSuspend")
    public static final class C12532d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44694a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FamilyViewModel f44695b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AddNewMemberViewModel f44696c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12532d(FamilyViewModel familyViewModel, AddNewMemberViewModel addNewMemberViewModel, Continuation<? super C12532d> continuation) {
            super(2, continuation);
            this.f44695b = familyViewModel;
            this.f44696c = addNewMemberViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12532d(this.f44695b, this.f44696c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12532d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object value;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44694a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4853a0 c4853a0 = new C4853a0(this.f44695b.getFamilyMemberDetailsFlow());
                this.f44694a = 1;
                obj = C12947Q0.m16692v(c4853a0, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            FamilyMemberDetailsResponse familyMemberDetailsResponse = (FamilyMemberDetailsResponse) obj;
            List familyMembers = familyMemberDetailsResponse.getFamilyMembers();
            List<InvitationsFromFamily> list = C10085x.f36819a;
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
            InterfaceC4871j0 interfaceC4871j0 = this.f44696c._state;
            do {
                value = interfaceC4871j0.getValue();
            } while (!interfaceC4871j0.compareAndSet(value, C12531c.m16392a((C12531c) value, null, null, false, false, null, new Integer(size2), 63)));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.AddNewMemberViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.AddNewMemberViewModel$loadRestrictionState$1", m24904f = "AddNewMemberViewModel.kt", m24905l = {C13449BR.footerAction}, m24906m = "invokeSuspend")
    public static final class C12533e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44697a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FamilyViewModel f44698b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AddNewMemberViewModel f44699c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12533e(FamilyViewModel familyViewModel, AddNewMemberViewModel addNewMemberViewModel, Continuation<? super C12533e> continuation) {
            super(2, continuation);
            this.f44698b = familyViewModel;
            this.f44699c = addNewMemberViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12533e(this.f44698b, this.f44699c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12533e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object value;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44697a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4864g<Boolean> interfaceC4864gIsRestrictedAccountFlow = this.f44698b.isRestrictedAccountFlow();
                this.f44697a = 1;
                obj = C12947Q0.m16692v(interfaceC4864gIsRestrictedAccountFlow, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Boolean bool = (Boolean) obj;
            InterfaceC4871j0 interfaceC4871j0 = this.f44699c._state;
            do {
                value = interfaceC4871j0.getValue();
            } while (!interfaceC4871j0.compareAndSet(value, C12531c.m16392a((C12531c) value, null, null, false, false, bool, null, 95)));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.AddNewMemberViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.AddNewMemberViewModel$queryContacts$2", m24904f = "AddNewMemberViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C12534f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<? extends C12530b>>, Object> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f44701b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12534f(String str, Continuation<? super C12534f> continuation) {
            super(2, continuation);
            this.f44701b = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddNewMemberViewModel.this.new C12534f(this.f44701b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<? extends C12530b>> continuation) {
            return ((C12534f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object value;
            C10359b c10359bM560d;
            C10085x c10085x = C10085x.f36819a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            AddNewMemberViewModel addNewMemberViewModel = AddNewMemberViewModel.this;
            ContentResolver contentResolver = addNewMemberViewModel.getApplication().getApplicationContext().getContentResolver();
            try {
                Cursor cursorQuery = contentResolver.query(ContactsContract.CommonDataKinds.Email.CONTENT_URI, AddNewMemberViewModel.PROJECTION, AddNewMemberViewModel.SELECTION, new String[]{"%" + this.f44701b + "%"}, null);
                if (cursorQuery != null) {
                    try {
                        C10359b c10359bM565i = C0354c.m565i();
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
                                c10359bM565i.add(new C12530b(j10, string2, string, cursorQuery.getString(columnIndexOrThrow4)));
                            }
                        }
                        c10359bM560d = C0354c.m560d(c10359bM565i);
                        cursorQuery.close();
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C0354c.m563g(cursorQuery, th2);
                            throw th3;
                        }
                    }
                } else {
                    c10359bM560d = null;
                }
                return c10359bM560d == null ? c10085x : c10359bM560d;
            } catch (SecurityException unused) {
                String unused2 = AddNewMemberViewModel.TAG;
                InterfaceC4871j0 interfaceC4871j0 = addNewMemberViewModel._state;
                do {
                    value = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value, C12531c.m16392a((C12531c) value, null, null, false, false, null, null, C13449BR.elapsedTimeFormatted)));
            } catch (Exception unused3) {
                String unused4 = AddNewMemberViewModel.TAG;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.model.AddNewMemberViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.icloud2.model.AddNewMemberViewModel$search$2", m24904f = "AddNewMemberViewModel.kt", m24905l = {C13449BR.isCollaborative, C13449BR.isDarkArtwork}, m24906m = "invokeSuspend")
    public static final class C12535g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f44702a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f44704c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12535g(String str, Continuation<? super C12535g> continuation) {
            super(2, continuation);
            this.f44704c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddNewMemberViewModel.this.new C12535g(this.f44704c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C12535g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r12 == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object value;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f44702a;
            AddNewMemberViewModel addNewMemberViewModel = AddNewMemberViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f44702a = 1;
                if (C4075S.m6178b(AddNewMemberViewModel.SEARCH_DEBOUNCE_MS, this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            List list = (List) obj;
            InterfaceC4871j0 interfaceC4871j0 = addNewMemberViewModel._state;
            do {
                value = interfaceC4871j0.getValue();
            } while (!interfaceC4871j0.compareAndSet(value, C12531c.m16392a((C12531c) value, null, list, false, false, null, null, C13449BR.downloaded)));
            return Unit.f64582a;
            this.f44702a = 2;
            obj = addNewMemberViewModel.queryContacts(this.f44704c, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddNewMemberViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C12531c(0));
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
        this.needsSearchFieldFocus = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$6$lambda$5(InterfaceC21233l interfaceC21233l, C12530b c12530b) {
        interfaceC21233l.invoke(c12530b);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object queryContacts(String str, Continuation<? super List<C12530b>> continuation) {
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6224f(ExecutorC7857b.f26834b, new C12534f(str, null), continuation);
    }

    public final boolean getNeedsSearchFieldFocus() {
        return this.needsSearchFieldFocus;
    }

    public final List<AbstractC15100b> getPreferenceItems(C12531c state, final InterfaceC21233l<? super C12530b, Unit> onContactClick, InterfaceC21222a<Unit> onCreateChildAccountClick) {
        C19981l.m26525g(state, "state");
        C19981l.m26525g(onContactClick, "onContactClick");
        C19981l.m26525g(onCreateChildAccountClick, "onCreateChildAccountClick");
        Context applicationContext = getApplication().getApplicationContext();
        int length = state.f44687a.length();
        C10085x c10085x = C10085x.f36819a;
        if (length != 0) {
            List<C12530b> list = state.f44688b;
            if (!list.isEmpty()) {
                List<C12530b> list2 = list;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                for (final C12530b c12530b : list2) {
                    String str = c12530b.f44684b;
                    int length2 = str.length();
                    String str2 = c12530b.f44685c;
                    String str3 = length2 == 0 ? str2 : str;
                    String str4 = c12530b.f44684b;
                    String str5 = str4.length() > 0 ? str2 : null;
                    if (str4.length() != 0) {
                        str2 = str4;
                    }
                    arrayList.add(new AbstractC15100b.b.a(str3, str5, C10162c.m14705b(str2), c12530b.f44686d, null, new InterfaceC21222a() { // from class: c9.a
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            return AddNewMemberViewModel.getPreferenceItems$lambda$6$lambda$5(onContactClick, c12530b);
                        }
                    }, 714));
                }
                return C0354c.m568l(new AbstractC15100b.a(null, arrayList, null, 59));
            }
        } else if (C19981l.m26521c(state.f44692f, Boolean.FALSE)) {
            String string = applicationContext.getString(R.string.settings_family_create_child_appleid_button_subtitle);
            String string2 = applicationContext.getString(R.string.settings_family_create_child_appleid_button);
            C19981l.m26524f(string2, "getString(...)");
            return C0354c.m568l(new AbstractC15100b.a(null, C0354c.m568l(new AbstractC15100b.b.C26191b(string2, null, false, null, null, onCreateChildAccountClick, 382)), string, 51));
        }
        return c10085x;
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4899x0<C12531c> getState() {
        return this.state;
    }

    public final boolean hasContactsPermission() {
        return C20117a.m26661a(getApplication().getApplicationContext(), "android.permission.READ_CONTACTS") == 0;
    }

    public final void loadRemainingMemberSlots(FamilyViewModel familyViewModel) {
        C19981l.m26525g(familyViewModel, "familyViewModel");
        if (this._state.getValue().f44693g != null) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12532d(familyViewModel, this, null), 3);
    }

    public final void loadRestrictionState(FamilyViewModel familyViewModel) {
        C19981l.m26525g(familyViewModel, "familyViewModel");
        if (this._state.getValue().f44692f != null) {
            return;
        }
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12533e(familyViewModel, this, null), 3);
    }

    public final void onSearchFieldFocused() {
        this.needsSearchFieldFocus = false;
    }

    public final void search(String term) {
        String str;
        C19981l.m26525g(term, "term");
        InterfaceC4124r0 interfaceC4124r0 = this.searchJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        boolean z10 = term.length() > 0 && this._state.getValue().f44689c;
        InterfaceC4871j0<C12531c> interfaceC4871j0 = this._state;
        while (true) {
            C12531c value = interfaceC4871j0.getValue();
            C12531c c12531c = value;
            str = term;
            if (interfaceC4871j0.compareAndSet(value, C12531c.m16392a(c12531c, str, z10 ? c12531c.f44688b : C10085x.f36819a, false, z10, null, null, C13449BR.displayTextTitle))) {
                break;
            } else {
                term = str;
            }
        }
        if (z10) {
            this.searchJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C12535g(str, null), 3);
        }
    }

    public final void setContactsPermission(boolean isGranted) {
        boolean z10;
        InterfaceC4871j0<C12531c> interfaceC4871j0 = this._state;
        while (true) {
            C12531c value = interfaceC4871j0.getValue();
            z10 = isGranted;
            if (interfaceC4871j0.compareAndSet(value, C12531c.m16392a(value, null, null, z10, false, null, null, 107))) {
                break;
            } else {
                isGranted = z10;
            }
        }
        if (z10) {
            search(this._state.getValue().f44687a);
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

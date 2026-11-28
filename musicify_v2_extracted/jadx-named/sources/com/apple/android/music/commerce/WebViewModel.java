package com.apple.android.music.commerce;

import ai.C8541r;
import ai.InterfaceC8527d;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9180n;
import bi.C10086y;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.commerce.jsinterface.helper.Telephony;
import com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.model.BaseStorePlatformResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.serialization.GsonFactory;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.utils.C15484C;
import com.apple.android.music.utils.C15500I0;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.utils.C15546c;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15597y;
import com.apple.android.music.utils.C15599z;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import lb.C20307b;
import p035Bd.C0354c;
import p067D1.C0767v;
import p118F9.C1364j;
import p137G7.C1577e;
import p137G7.C1578f;
import p149Gj.C1708A;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p152H1.C1878n;
import p158H7.C1904a;
import p174I3.C2252x;
import p195J3.C2505j;
import p270Mh.C3747a;
import p270Mh.C3759m;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p324P9.C4589a;
import p324P9.C4594f;
import p326Pb.C4603e;
import p347Qb.C4777a;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p363R6.C5033b;
import p484X6.C7680e;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19418a1;
import p712ja.C19424c1;
import p713jb.C19494s;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;
import p883tb.C23314g;
import p890u3.C23408a;
import p979yh.C25431a;
import p994zb.C25782j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 þ\u00012\u00020\u0001:\u0002ÿ\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010 \u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u000f¢\u0006\u0004\b'\u0010\u0019J\u0015\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u000b¢\u0006\u0004\b)\u0010\u000eJ\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010+J\u001b\u0010.\u001a\u0004\u0018\u00010\u000f2\b\u0010-\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u0004\u0018\u0001012\b\u00100\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\b¢\u0006\u0004\b4\u0010+J\r\u00105\u001a\u00020\b¢\u0006\u0004\b5\u0010+J\u000f\u00106\u001a\u00020\bH\u0014¢\u0006\u0004\b6\u0010+J\r\u00107\u001a\u00020\b¢\u0006\u0004\b7\u0010+J\u0017\u00108\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u000b¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\u000b¢\u0006\u0004\b?\u0010=J\u0019\u0010@\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b@\u00109J1\u0010D\u001a\u00020\b2\"\u0010C\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`B¢\u0006\u0004\bD\u0010EJ+\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0H2\u0006\u0010F\u001a\u00020\u001d2\b\u0010G\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bL\u0010\u0019J\u0015\u0010N\u001a\u00020\b2\u0006\u0010M\u001a\u00020\u001d¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u001d¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u00020\b2\u0006\u0010R\u001a\u00020\u001d¢\u0006\u0004\bS\u0010OJ!\u0010V\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u001d2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bV\u0010WJ\u001b\u0010Z\u001a\u00020\b2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\b0X¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\\\u0010]J&\u0010`\u001a\u00020\b2\u0014\u0010_\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\b0^H\u0082@¢\u0006\u0004\b`\u0010aJ\u001b\u0010c\u001a\u00020\b2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bc\u0010\u0019J\u001c\u0010e\u001a\u0004\u0018\u00010d2\b\u00100\u001a\u0004\u0018\u00010\u000fH\u0082@¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\bH\u0002¢\u0006\u0004\bg\u0010+R$\u0010h\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010\u000eR$\u0010U\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010\u0019R\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020\u000f0q8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR!\u0010w\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030v0q8\u0006¢\u0006\f\n\u0004\bw\u0010s\u001a\u0004\bx\u0010uR\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020\u001d0q8\u0006¢\u0006\f\n\u0004\by\u0010s\u001a\u0004\bz\u0010uR\u001f\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0{8\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR5\u0010\u0080\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b`B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R5\u0010\u0082\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b`B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0081\u0001R\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010mR9\u0010\u0084\u0001\u001a\"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010Aj\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u0001`B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0081\u0001R\u0019\u0010\u0085\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R,\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010mR\u0018\u0010:\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010mR\u0018\u0010K\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010mR\u001a\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010mR3\u0010C\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bC\u0010\u0081\u0001R%\u0010\u0090\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001a\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010mR\u0017\u0010R\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bR\u0010\u0086\u0001R0\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001e\u0010\u0099\u0001\u001a\u00020\u001d8\u0014X\u0094D¢\u0006\u000f\n\u0006\b\u0099\u0001\u0010\u0086\u0001\u001a\u0005\b\u0099\u0001\u0010QR+\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R(\u0010§\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b§\u0001\u0010i\u001a\u0005\b¨\u0001\u0010k\"\u0005\b©\u0001\u0010\u000eR,\u0010«\u0001\u001a\u0005\u0018\u00010ª\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R&\u0010±\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010m\u001a\u0005\b²\u0001\u0010o\"\u0005\b³\u0001\u0010\u0019R'\u0010´\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b´\u0001\u0010\u0086\u0001\u001a\u0005\b´\u0001\u0010Q\"\u0005\bµ\u0001\u0010OR'\u0010¶\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¶\u0001\u0010\u0086\u0001\u001a\u0005\b¶\u0001\u0010Q\"\u0005\b·\u0001\u0010OR'\u0010¸\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¸\u0001\u0010\u0086\u0001\u001a\u0005\b¸\u0001\u0010Q\"\u0005\b¹\u0001\u0010OR'\u0010º\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bº\u0001\u0010\u0086\u0001\u001a\u0005\bº\u0001\u0010Q\"\u0005\b»\u0001\u0010OR,\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R(\u0010Ã\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÃ\u0001\u0010m\u001a\u0005\bÄ\u0001\u0010o\"\u0005\bÅ\u0001\u0010\u0019R(\u0010Æ\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÆ\u0001\u0010m\u001a\u0005\bÇ\u0001\u0010o\"\u0005\bÈ\u0001\u0010\u0019R)\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b-\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R&\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0010\u0010m\u001a\u0005\bÎ\u0001\u0010o\"\u0005\bÏ\u0001\u0010\u0019R(\u0010Ð\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÐ\u0001\u0010m\u001a\u0005\bÑ\u0001\u0010o\"\u0005\bÒ\u0001\u0010\u0019R'\u0010Ó\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÓ\u0001\u0010\u0086\u0001\u001a\u0005\bÓ\u0001\u0010Q\"\u0005\bÔ\u0001\u0010OR(\u0010Õ\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÕ\u0001\u0010m\u001a\u0005\bÖ\u0001\u0010o\"\u0005\b×\u0001\u0010\u0019R(\u0010Ø\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bØ\u0001\u0010m\u001a\u0005\bÙ\u0001\u0010o\"\u0005\bÚ\u0001\u0010\u0019R(\u0010Û\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÛ\u0001\u0010m\u001a\u0005\bÜ\u0001\u0010o\"\u0005\bÝ\u0001\u0010\u0019R(\u0010Þ\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÞ\u0001\u0010m\u001a\u0005\bß\u0001\u0010o\"\u0005\bà\u0001\u0010\u0019R(\u0010á\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bá\u0001\u0010m\u001a\u0005\bâ\u0001\u0010o\"\u0005\bã\u0001\u0010\u0019R,\u0010å\u0001\u001a\u0005\u0018\u00010ä\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001\"\u0006\bé\u0001\u0010ê\u0001R,\u0010ì\u0001\u001a\u0005\u0018\u00010ë\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bì\u0001\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001\"\u0006\bð\u0001\u0010ñ\u0001R2\u0010ò\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u000e¢\u0006\u0015\n\u0005\bò\u0001\u0010i\u001a\u0005\bó\u0001\u0010k\"\u0005\bô\u0001\u0010\u000eR'\u0010õ\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bõ\u0001\u0010\u0086\u0001\u001a\u0005\bõ\u0001\u0010Q\"\u0005\bö\u0001\u0010OR\u001a\u0010÷\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b÷\u0001\u0010mR(\u0010ø\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bø\u0001\u0010m\u001a\u0005\bù\u0001\u0010o\"\u0005\bú\u0001\u0010\u0019R\u001c\u0010ü\u0001\u001a\u0005\u0018\u00010û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001¨\u0006\u0080\u0002"}, m26487d2 = {"Lcom/apple/android/music/commerce/WebViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroid/content/Context;", "context", "", "createWebView", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "extras", "populateParamsFromBundle", "(Landroid/os/Bundle;)V", "", "url", "Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;", "listener", "initITunes", "(Ljava/lang/String;Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V", "updateITunesListener", "(Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V", "phoneNumber", "setCarrierBundlePhoneNumber", "(Ljava/lang/String;)V", "Landroidx/fragment/app/o;", "fragment", "carrierCallback", "", "isDeeplink", "isInternalLink", "checkCarrierStatus", "(Landroidx/fragment/app/o;Ljava/lang/String;ZZ)V", "adamId", "callback", "getStorePlatformData", "(Ljava/lang/String;Ljava/lang/String;)V", "js", "postJs", "bundle", "makeHttpRequest", "doRequestAfterInitData", "()V", "Lcom/apple/android/music/storeapi/model/Bag;", "bag", "getUrlFromParams", "(Lcom/apple/android/music/storeapi/model/Bag;)Ljava/lang/String;", "requestUrl", "Ltb/c$a;", "getRequest", "(Ljava/lang/String;)Ltb/c$a;", "onPageClosed", "clear", "onCleared", "startListeningForSMS", "getCreateButtonForUrl", "(Ljava/lang/String;)Landroid/os/Bundle;", "originalUrl", "createBtn", "mapOriginalUrlToCreateBtn", "(Ljava/lang/String;Landroid/os/Bundle;)V", "removeBtn", "mapOriginalUrlToRemoveBtn", "getRemoveButtonForUrl", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", AccountProperties.Cookies, "setCookies", "(Ljava/util/HashMap;)V", "updateWithITunesProtocolString", "protocolString", "", "getCookies", "(ZLjava/lang/String;)Ljava/util/Map;", "subscriptionOffersString", "setSubscriptionOffersString", "update", "updateButtonsOnPageFinished", "(Z)V", "shouldUpdateButtonsOnPageFinished", "()Z", "isNativeBuyFlow", "setIsNativeBuyFlow", "forceCheck", "subscriptionCheckCallback", "checkSubscriptionStatus", "(ZLjava/lang/String;)V", "Lkotlin/Function0;", "onSignOut", "signOut", "(Loi/a;)V", "getJSParameter", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "onTokenReceived", "createIntegrityToken", "(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "integrityToken", "initiateRequest", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "createMainRequest", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "releaseWebView", "waitForLatestSubStatusToCloseBundle", "Landroid/os/Bundle;", "getWaitForLatestSubStatusToCloseBundle", "()Landroid/os/Bundle;", "setWaitForLatestSubStatusToCloseBundle", "Ljava/lang/String;", "getSubscriptionCheckCallback", "()Ljava/lang/String;", "setSubscriptionCheckCallback", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "postJsLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getPostJsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/common/T0;", "urlRequestLiveData", "getUrlRequestLiveData", "loaderLiveData", "getLoaderLiveData", "Landroidx/lifecycle/H;", "cipEligibleLiveResult", "Landroidx/lifecycle/H;", "getCipEligibleLiveResult", "()Landroidx/lifecycle/H;", "originalUrlToRemoveBtn", "Ljava/util/HashMap;", "originalUrlToCreateBtn", "bagKey", "params", "updateJSButtons", "Z", "Lcom/apple/android/music/commerce/jsinterface/ITunes;", "iTunes", "Lcom/apple/android/music/commerce/jsinterface/ITunes;", "getITunes", "()Lcom/apple/android/music/commerce/jsinterface/ITunes;", "setITunes", "(Lcom/apple/android/music/commerce/jsinterface/ITunes;)V", "playItemStorePlatformData", "currentTab", "storeLocString", "Ljava/util/Map;", Event.PAGE_CONTEXT, "LG7/e;", "value", "webView", "LG7/e;", "getWebView", "()LG7/e;", "isIntegrityVerificationNeeded", "targetFragment", "Landroidx/fragment/app/o;", "getTargetFragment", "()Landroidx/fragment/app/o;", "setTargetFragment", "(Landroidx/fragment/app/o;)V", "", "requestCode", "I", "getRequestCode", "()I", "setRequestCode", "(I)V", "httpRequestResumeBundle", "getHttpRequestResumeBundle", "setHttpRequestResumeBundle", "Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;", "currentUpButton", "Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;", "getCurrentUpButton", "()Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;", "setCurrentUpButton", "(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;)V", "currentlyLoadedUrl", "getCurrentlyLoadedUrl", "setCurrentlyLoadedUrl", "isPurchaseWasInProcess", "setPurchaseWasInProcess", "isCarrierLinked", "setCarrierLinked", "isCarrierDoubled", "setCarrierDoubled", "isCarrierDoubledExternal", "setCarrierDoubledExternal", "Lcom/apple/android/music/utils/y$c;", "carrierStatus", "Lcom/apple/android/music/utils/y$c;", "getCarrierStatus", "()Lcom/apple/android/music/utils/y$c;", "setCarrierStatus", "(Lcom/apple/android/music/utils/y$c;)V", "externalUrl", "getExternalUrl", "setExternalUrl", "reason", "getReason", "setReason", "Lcom/apple/android/music/storeapi/model/Bag;", "getBag", "()Lcom/apple/android/music/storeapi/model/Bag;", "setBag", "(Lcom/apple/android/music/storeapi/model/Bag;)V", "getUrl", "setUrl", Event.PAGE_TYPE, "getPageType", "setPageType", "isSubscriptionWasSuccess", "setSubscriptionWasSuccess", "userName", "getUserName", "setUserName", "password", "getPassword", "setPassword", "authenticationCallback", "getAuthenticationCallback", "setAuthenticationCallback", "buyCallback", "getBuyCallback", "setBuyCallback", "buyParams", "getBuyParams", "setBuyParams", "Lcom/apple/android/music/model/subscription/MusicStatus;", "musicStatus", "Lcom/apple/android/music/model/subscription/MusicStatus;", "getMusicStatus", "()Lcom/apple/android/music/model/subscription/MusicStatus;", "setMusicStatus", "(Lcom/apple/android/music/model/subscription/MusicStatus;)V", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "subscriptionStatus", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getSubscriptionStatus", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "setSubscriptionStatus", "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V", "toolbarBundle", "getToolbarBundle", "setToolbarBundle", "isAccountCreated", "setAccountCreated", "referrerPackage", "cipAccountType", "getCipAccountType", "setCipAccountType", "Lcom/apple/android/music/utils/y;", "carrierHandler", "Lcom/apple/android/music/utils/y;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class WebViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "WebViewModel";
    private static ITunes.CarrierWrapper carrierWrapper;
    private String authenticationCallback;
    private Bag bag;
    private String bagKey;
    private String buyCallback;
    private String buyParams;
    private C15597y carrierHandler;
    private C15597y.c carrierStatus;
    private String cipAccountType;
    private final AbstractC9138H<String> cipEligibleLiveResult;
    private HashMap<String, String> cookies;
    private String currentTab;
    private ITunes.JSButtons currentUpButton;
    private String currentlyLoadedUrl;
    private String externalUrl;
    private Bundle httpRequestResumeBundle;
    private ITunes iTunes;
    private boolean isAccountCreated;
    private boolean isCarrierDoubled;
    private boolean isCarrierDoubledExternal;
    private boolean isCarrierLinked;
    private final boolean isIntegrityVerificationNeeded;
    private boolean isNativeBuyFlow;
    private boolean isPurchaseWasInProcess;
    private boolean isSubscriptionWasSuccess;
    private final SingleLiveEventObservable<Boolean> loaderLiveData;
    private MusicStatus musicStatus;
    private String originalUrl;
    private HashMap<String, Bundle> originalUrlToCreateBtn;
    private HashMap<String, Bundle> originalUrlToRemoveBtn;
    private String pageContext;
    private String pageType;
    private HashMap<String, String> params;
    private String password;
    private String playItemStorePlatformData;
    private final SingleLiveEventObservable<String> postJsLiveData;
    private String reason;
    public String referrerPackage;
    private int requestCode;
    private Map<String, String> storeLocString;
    private String subscriptionCheckCallback;
    private String subscriptionOffersString;
    private SubscriptionStatus subscriptionStatus;
    private ComponentCallbacksC9028o targetFragment;
    private Bundle toolbarBundle;
    private boolean updateJSButtons;
    private String url;
    private final SingleLiveEventObservable<C11590T0<?>> urlRequestLiveData;
    private String userName;
    private Bundle waitForLatestSubStatusToCloseBundle;
    private C1577e webView;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.WebViewModel$checkCarrierStatus$1", m24904f = "WebViewModel.kt", m24905l = {C13449BR.isHidden}, m24906m = "invokeSuspend")
    public static final class C11241b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41082a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f41083b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ WebViewModel f41084c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f41085d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f41086e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ComponentCallbacksC9028o f41087f;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ WebViewModel f41088a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f41089b;

            public a(WebViewModel webViewModel, String str) {
                this.f41088a = webViewModel;
                this.f41089b = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m15627a(C15597y.c cVar, String str, boolean z10, String str2, String str3) {
                WebViewModel webViewModel = this.f41088a;
                webViewModel.setCarrierStatus(cVar);
                String unused = WebViewModel.TAG;
                Objects.toString(cVar);
                String carrierResponseWrapped = ITunes.getCarrierResponseWrapped(WebViewModel.carrierWrapper, cVar != null ? cVar.name() : null, str, z10, str2, str3);
                String str4 = this.f41089b;
                if (str4 != null) {
                    webViewModel.postJs(C2505j.m3999e("javascript:", str4, "('", carrierResponseWrapped, "');"));
                }
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$b$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ WebViewModel f41090a;

            public b(WebViewModel webViewModel) {
                this.f41090a = webViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m15628a(String str) {
                Telephony telephony;
                if (str == null) {
                    str = "";
                }
                WebViewModel webViewModel = this.f41090a;
                ITunes iTunes = webViewModel.getITunes();
                if (iTunes != null && (telephony = iTunes.getTelephony()) != null) {
                    telephony.setPhoneNumber(str);
                }
                webViewModel.postJs("javascript:Android.carrierPhoneNumberRequestFinished('" + str + "');");
            }

            /* JADX INFO: renamed from: b */
            public final void m15629b(String str) {
                if (str == null) {
                    str = "";
                }
                this.f41090a.postJs(C1364j.m2297c("javascript:Android.carrierSMSListenerFinished('", str, "');"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11241b(String str, WebViewModel webViewModel, boolean z10, boolean z11, ComponentCallbacksC9028o componentCallbacksC9028o, Continuation<? super C11241b> continuation) {
            super(2, continuation);
            this.f41083b = str;
            this.f41084c = webViewModel;
            this.f41085d = z10;
            this.f41086e = z11;
            this.f41087f = componentCallbacksC9028o;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11241b(this.f41083b, this.f41084c, this.f41085d, this.f41086e, this.f41087f, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11241b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String strSubstring;
            String strSubstring2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41082a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4777a c4777a = C4777a.f15977a;
                this.f41082a = 1;
                obj = C4777a.m7050d(c4777a, false, this, 3);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            SubscriptionStatus subscriptionStatus = (SubscriptionStatus) obj;
            WebViewModel webViewModel = this.f41084c;
            String str = this.f41083b;
            if (subscriptionStatus != null) {
                String unused = WebViewModel.TAG;
                subscriptionStatus.toString();
                if (str != null) {
                    WebViewModel.carrierWrapper = new ITunes.CarrierWrapper(ITunes.getSubscriptionWrapper(subscriptionStatus));
                    ITunes.CarrierWrapper carrierWrapper = WebViewModel.carrierWrapper;
                    if (carrierWrapper != null) {
                        carrierWrapper.setFinal(false);
                    }
                    webViewModel.postJs(C2505j.m3999e("javascript:", str, "('", new Gson().toJson(WebViewModel.carrierWrapper), "');"));
                }
                String unused2 = WebViewModel.TAG;
                webViewModel.carrierHandler = new C15597y(this.f41087f, new a(webViewModel, str), new b(webViewModel));
                C15597y c15597y = webViewModel.carrierHandler;
                if (c15597y != null) {
                    boolean z10 = this.f41085d;
                    c15597y.f52852g = z10;
                    if (C19418a1.m25762c() == CarrierStatus.UNDEFINED) {
                        Context context = c15597y.f52849d;
                        String simOperatorName = null;
                        if (C15597y.d.m19494a(context) != null) {
                            String strM19494a = C15597y.d.m19494a(context);
                            C19981l.m26522d(strM19494a);
                            strSubstring = strM19494a.substring(0, 3);
                            C19981l.m26524f(strSubstring, "substring(...)");
                        } else {
                            strSubstring = null;
                        }
                        if (C15597y.d.m19494a(context) != null) {
                            String strM19494a2 = C15597y.d.m19494a(context);
                            C19981l.m26522d(strM19494a2);
                            strSubstring2 = strM19494a2.substring(3);
                            C19981l.m26524f(strSubstring2, "substring(...)");
                        } else {
                            strSubstring2 = null;
                        }
                        C15484C c15484c = new C15484C(c15597y);
                        b bVar = c15597y.f52848c;
                        if (bVar != null) {
                            bVar.f41090a.postJs("javascript:Android.carrierCheckRequestStarted();");
                        }
                        String guid = C20236f0.m26744z().m6894a().m16345a();
                        C15597y.d.m19495b(context);
                        if (C15597y.d.m19495b(context).getSimState() == 5) {
                            C15597y.d.m19495b(context);
                            simOperatorName = C15597y.d.m19495b(context).getSimOperatorName();
                        }
                        C19981l.m26525g(guid, "guid");
                        C3759m c3759mM32294i = new C3747a(new C1904a(strSubstring, strSubstring2, guid, simOperatorName)).m32294i(C25431a.m31570a());
                        C15599z c15599z = new C15599z(z10, this.f41086e, c15484c, bVar);
                        C11497D0 c11497d0 = new C11497D0();
                        c11497d0.f41620a = new C2252x(c15484c, 6);
                        c3759mM32294i.m32295j(c15599z, c11497d0.m15767a());
                    } else {
                        AbstractC4310e abstractC4310e = (AbstractC4310e) C19418a1.f62235H.getValue();
                        if (abstractC4310e != null) {
                        }
                        c15597y.m19488b();
                    }
                }
            } else {
                String unused3 = WebViewModel.TAG;
                if (str != null) {
                    webViewModel.postJs("javascript:" + str + "(null);");
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.WebViewModel$checkSubscriptionStatus$1", m24904f = "WebViewModel.kt", m24905l = {700}, m24906m = "invokeSuspend")
    public static final class C11242c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41091a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f41092b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11242c(boolean z10, Continuation<? super C11242c> continuation) {
            super(2, continuation);
            this.f41092b = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11242c(this.f41092b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11242c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41091a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4777a c4777a = C4777a.f15977a;
                this.f41091a = 1;
                if (C4777a.m7050d(c4777a, this.f41092b, this, 2) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.WebViewModel", m24904f = "WebViewModel.kt", m24905l = {492}, m24906m = "createIntegrityToken")
    public static final class C11243d extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public InterfaceC21233l f41093a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f41094b;

        /* JADX INFO: renamed from: d */
        public int f41096d;

        public C11243d(Continuation<? super C11243d> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f41094b = obj;
            this.f41096d |= Integer.MIN_VALUE;
            return WebViewModel.this.createIntegrityToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.WebViewModel", m24904f = "WebViewModel.kt", m24905l = {585}, m24906m = "createMainRequest")
    public static final class C11244e extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f41097a;

        /* JADX INFO: renamed from: c */
        public int f41099c;

        public C11244e(Continuation<? super C11244e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f41097a = obj;
            this.f41099c |= Integer.MIN_VALUE;
            return WebViewModel.this.createMainRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11245f extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = WebViewModel.TAG;
            th2.getMessage();
            C5033b.m7330f(WebViewModel.TAG, "Error in doRequestAfterInitData " + th2.getMessage(), false);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.WebViewModel$doRequestAfterInitData$1", m24904f = "WebViewModel.kt", m24905l = {479, 482}, m24906m = "invokeSuspend")
    public static final class C11246g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public WebViewModel f41100a;

        /* JADX INFO: renamed from: b */
        public int f41101b;

        public C11246g(Continuation<? super C11246g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebViewModel.this.new C11246g(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11246g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0078  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
        
            if (r2.createIntegrityToken(r7, r6) == r0) goto L20;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            WebViewModel webViewModel;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41101b;
            WebViewModel webViewModel2 = WebViewModel.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    webViewModel = this.f41100a;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            C20307b c20307bM1394e = C0767v.m1394e();
            this.f41100a = webViewModel2;
            this.f41101b = 1;
            obj = C20307b.m26789b(c20307bM1394e, null, this, 3);
            if (obj != enumC18475a) {
                webViewModel = webViewModel2;
            }
            return enumC18475a;
            webViewModel.setBag((Bag) obj);
            if (webViewModel2.getIsIntegrityVerificationNeeded()) {
                Context applicationContext = webViewModel2.getApplication().getApplicationContext();
                C19981l.m26524f(applicationContext, "getApplicationContext(...)");
                if (C15564i.m19439v(applicationContext)) {
                    String unused = WebViewModel.TAG;
                    webViewModel2.getIsIntegrityVerificationNeeded();
                    Context applicationContext2 = webViewModel2.getApplication().getApplicationContext();
                    C19981l.m26524f(applicationContext2, "getApplicationContext(...)");
                    C15564i.m19439v(applicationContext2);
                    C1578f c1578f = new C1578f(webViewModel2, 0);
                    this.f41100a = null;
                    this.f41101b = 2;
                } else {
                    WebViewModel.initiateRequest$default(webViewModel2, null, 1, null);
                }
            } else {
                WebViewModel.initiateRequest$default(webViewModel2, null, 1, null);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.WebViewModel$getStorePlatformData$1", m24904f = "WebViewModel.kt", m24905l = {330}, m24906m = "invokeSuspend")
    public static final class C11247h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41103a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List<String> f41104b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f41105c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ WebViewModel f41106d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f41107e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11247h(List<String> list, String str, WebViewModel webViewModel, String str2, Continuation<? super C11247h> continuation) {
            super(2, continuation);
            this.f41104b = list;
            this.f41105c = str;
            this.f41106d = webViewModel;
            this.f41107e = str2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11247h(this.f41104b, this.f41105c, this.f41106d, this.f41107e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11247h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws IOException {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41103a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C0767v.m1394e();
                this.f41103a = 1;
                obj = C25782j.m32200b(this.f41104b, LookupType.LOCKUP, this, 12);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            Response response = (Response) obj;
            InputStream inputStreamBodyAsInputStream = response != null ? response.bodyAsInputStream() : null;
            if (inputStreamBodyAsInputStream != null) {
                try {
                    Map<String, CollectionItemView> storePlatformData = ((BaseStorePlatformResponse) GsonFactory.createLockupGson().fromJson((Reader) new InputStreamReader(inputStreamBodyAsInputStream, C16311C.UTF8_NAME), BaseStorePlatformResponse.class)).getStorePlatformData();
                    if (storePlatformData == null) {
                        storePlatformData = C10086y.f36820a;
                    }
                    inputStreamBodyAsInputStream.close();
                    String unused = WebViewModel.TAG;
                    boolean zIsEmpty = storePlatformData.isEmpty();
                    String str = this.f41107e;
                    WebViewModel webViewModel = this.f41106d;
                    if (zIsEmpty) {
                        webViewModel.postJs("javascript:" + str + "('')");
                    } else {
                        String json = new Gson().toJson(storePlatformData.get(this.f41105c));
                        String unused2 = WebViewModel.TAG;
                        webViewModel.postJs(C2505j.m3999e("javascript:", str, "('", json, "')"));
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C0354c.m563g(inputStreamBodyAsInputStream, th2);
                        throw th3;
                    }
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11248i extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ WebViewModel f41108a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C11248i(WebViewModel webViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f41108a = webViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = WebViewModel.TAG;
            this.f41108a.getUrlRequestLiveData().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.WebViewModel$initiateRequest$1", m24904f = "WebViewModel.kt", m24905l = {515, 519}, m24906m = "invokeSuspend")
    public static final class C11249j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41109a;

        public C11249j(Continuation<? super C11249j> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebViewModel.this.new C11249j(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11249j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (r6 == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws IOException {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41109a;
            WebViewModel webViewModel = WebViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C15500I0 c15500i0 = C15500I0.f52516a;
                this.f41109a = 1;
                obj = c15500i0.m19351i(this);
                if (obj != enumC18475a) {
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
            Response response = (Response) obj;
            if (response != null) {
                String unused = WebViewModel.TAG;
                webViewModel.getUrlRequestLiveData().postValue(new C11590T0<>(EnumC11592U0.SUCCESS, response, null));
            } else {
                webViewModel.getUrlRequestLiveData().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, null));
            }
            return Unit.f64582a;
            webViewModel.storeLocString = (Map) obj;
            String urlFromParams = webViewModel.getUrlFromParams(webViewModel.getBag());
            String unused2 = WebViewModel.TAG;
            this.f41109a = 2;
            obj = webViewModel.createMainRequest(urlFromParams, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11250k extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ WebViewModel f41111a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Bundle f41112b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f41113c;

        /* JADX WARN: Illegal instructions before constructor call */
        public C11250k(WebViewModel webViewModel, Bundle bundle, String str) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f41111a = webViewModel;
            this.f41112b = bundle;
            this.f41113c = str;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            Bundle bundle;
            String unused = WebViewModel.TAG;
            WebViewModel webViewModel = this.f41111a;
            webViewModel.getLoaderLiveData().postValue(Boolean.FALSE);
            if (th2 instanceof C23314g) {
                int i10 = ((C23314g) th2).f77957a;
                if (i10 != 401 && i10 != 403) {
                    String str = "javascript:" + this.f41113c + "('" + th2.getMessage() + "');";
                    String unused2 = WebViewModel.TAG;
                    webViewModel.postJs(str);
                    return;
                }
                String unused3 = WebViewModel.TAG;
                Objects.toString(th2);
                webViewModel.setHttpRequestResumeBundle(this.f41112b);
                if (webViewModel.getCipAccountType() != null) {
                    bundle = new Bundle();
                    String unused4 = WebViewModel.TAG;
                    webViewModel.getCipAccountType();
                    bundle.putString("intent_key_auth_context", webViewModel.getCipAccountType());
                    bundle.putString("url", webViewModel.getUrl());
                } else {
                    bundle = null;
                }
                StoreListener.m19379c(new StoreListener.C15523c(bundle));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.WebViewModel$makeHttpRequest$2", m24904f = "WebViewModel.kt", m24905l = {C13449BR.tileUrl}, m24906m = "invokeSuspend")
    public static final class C11251l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41114a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC23310c.a f41115b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f41116c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ WebViewModel f41117d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11251l(AbstractC23310c.a aVar, String str, WebViewModel webViewModel, Continuation<? super C11251l> continuation) {
            super(2, continuation);
            this.f41115b = aVar;
            this.f41116c = str;
            this.f41117d = webViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11251l(this.f41115b, this.f41116c, this.f41117d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11251l) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws IOException {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41114a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C23309b c23309bM29618a = this.f41115b.m29618a();
                this.f41114a = 1;
                obj = AbstractC23310c.m29616a(c23309bM29618a, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C23313f c23313f = (C23313f) obj;
            C1878n.m3126i(c23313f);
            String unused = WebViewModel.TAG;
            B b10 = c23313f.f77956b;
            String strContentType = b10.contentType();
            if (strContentType == null) {
                strContentType = "";
            }
            boolean zM2849F = C1708A.m2849F(strContentType, "xml", false);
            WebViewModel webViewModel = this.f41117d;
            String strM3999e = this.f41116c;
            if (zM2849F) {
                try {
                    Map<String, Object> mapM6904e = C4603e.m6904e(new ByteArrayInputStream(b10.getBody()));
                    if (mapM6904e.isEmpty()) {
                        strM3999e = "javascript:" + strM3999e + "('');";
                    } else {
                        String json = new Gson().toJson(mapM6904e);
                        C19981l.m26524f(json, "toJson(...)");
                        String strM2970B = C1732w.m2970B(json, "\\n", "\\\\n");
                        String unused2 = WebViewModel.TAG;
                        strM3999e = "javascript:" + strM3999e + "('" + strM2970B + "');";
                    }
                } catch (Exception unused3) {
                    String unused4 = WebViewModel.TAG;
                    strM3999e = "javascript:" + strM3999e + "('');";
                }
            } else {
                strM3999e = C2505j.m3999e("javascript:", strM3999e, "('", webViewModel.getJSParameter(b10.bodyAsString()), "');");
            }
            String unused5 = WebViewModel.TAG;
            webViewModel.postJs(strM3999e);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.WebViewModel$signOut$1", m24904f = "WebViewModel.kt", m24905l = {707, 710}, m24906m = "invokeSuspend")
    public static final class C11252m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f41118a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21222a<Unit> f41119b;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$m$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.WebViewModel$signOut$1$2", m24904f = "WebViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<C4589a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC21222a<Unit> f41120a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f41120a = interfaceC21222a;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f41120a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(C4589a c4589a, Continuation<? super Unit> continuation) {
                return ((a) create(c4589a, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                this.f41120a.invoke();
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$m$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC4864g<C4589a> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4879n0 f41121a;

            /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$m$b$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC4866h {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4866h f41122a;

                /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$m$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.WebViewModel$signOut$1$invokeSuspend$$inlined$filter$1$2", m24904f = "WebViewModel.kt", m24905l = {50}, m24906m = "emit")
                public static final class C26145a extends AbstractC18775c {

                    /* JADX INFO: renamed from: a */
                    public /* synthetic */ Object f41123a;

                    /* JADX INFO: renamed from: b */
                    public int f41124b;

                    public C26145a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // gi.AbstractC18773a
                    public final Object invokeSuspend(Object obj) {
                        this.f41123a = obj;
                        this.f41124b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC4866h interfaceC4866h) {
                    this.f41122a = interfaceC4866h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p355Qj.InterfaceC4866h
                public final Object emit(Object obj, Continuation continuation) {
                    C26145a c26145a;
                    if (continuation instanceof C26145a) {
                        c26145a = (C26145a) continuation;
                        int i10 = c26145a.f41124b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c26145a.f41124b = i10 - Integer.MIN_VALUE;
                        } else {
                            c26145a = new C26145a(continuation);
                        }
                    } else {
                        c26145a = new C26145a(continuation);
                    }
                    Object obj2 = c26145a.f41123a;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = c26145a.f41124b;
                    if (i11 == 0) {
                        C8541r.m11034b(obj2);
                        if (((C4589a) obj).f15516a == EnumC15618e.ACCOUNT_CHANGE) {
                            c26145a.f41124b = 1;
                            if (this.f41122a.emit(obj, c26145a) == enumC18475a) {
                                return enumC18475a;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj2);
                    }
                    return Unit.f64582a;
                }
            }

            public b(InterfaceC4879n0 interfaceC4879n0) {
                this.f41121a = interfaceC4879n0;
            }

            @Override // p355Qj.InterfaceC4864g
            public final Object collect(InterfaceC4866h<? super C4589a> interfaceC4866h, Continuation continuation) {
                Object objCollect = this.f41121a.collect(new a(interfaceC4866h), continuation);
                return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11252m(InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super C11252m> continuation) {
            super(2, continuation);
            this.f41119b = interfaceC21222a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11252m(this.f41119b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11252m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            if (com.apple.android.music.library3.C12947Q0.m16681k(r1, r6, r5) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f41118a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7680e c7680e = C7680e.f26212a;
                this.f41118a = 1;
                if (c7680e.m10215d(this) != enumC18475a) {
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
            return Unit.f64582a;
            C4594f.f15522a.getClass();
            b bVar = new b(C4594f.f15531j);
            a aVar = new a(this.f41119b, null);
            this.f41118a = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.postJsLiveData = new SingleLiveEventObservable<>();
        this.urlRequestLiveData = new SingleLiveEventObservable<>();
        this.loaderLiveData = new SingleLiveEventObservable<>();
        C19418a1.f62237a.getClass();
        this.cipEligibleLiveResult = C9180n.m12819b(new C19424c1(C19418a1.m25760a()), null, 3);
        this.originalUrlToRemoveBtn = new HashMap<>();
        this.originalUrlToCreateBtn = new HashMap<>();
        this.cookies = new HashMap<>();
        this.storeLocString = C10086y.f36820a;
        this.currentlyLoadedUrl = "";
    }

    public static /* synthetic */ void checkSubscriptionStatus$default(WebViewModel webViewModel, boolean z10, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkSubscriptionStatus");
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        webViewModel.checkSubscriptionStatus(z10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object createIntegrityToken(InterfaceC21233l<? super String, Unit> interfaceC21233l, Continuation<? super Unit> continuation) {
        C11243d c11243d;
        if (continuation instanceof C11243d) {
            c11243d = (C11243d) continuation;
            int i10 = c11243d.f41096d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11243d.f41096d = i10 - Integer.MIN_VALUE;
            } else {
                c11243d = new C11243d(continuation);
            }
        } else {
            c11243d = new C11243d(continuation);
        }
        Object objM19390a = c11243d.f41094b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11243d.f41096d;
        if (i11 == 0) {
            C8541r.m11034b(objM19390a);
            C15546c c15546c = new C15546c();
            c11243d.f41093a = interfaceC21233l;
            c11243d.f41096d = 1;
            objM19390a = c15546c.m19390a(c11243d);
            if (objM19390a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC21233l = c11243d.f41093a;
            C8541r.m11034b(objM19390a);
        }
        interfaceC21233l.invoke((String) objM19390a);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object createMainRequest(String str, Continuation<? super Response> continuation) throws IOException {
        C11244e c11244e;
        C23313f c23313f;
        Response response;
        Request request;
        if (continuation instanceof C11244e) {
            c11244e = (C11244e) continuation;
            int i10 = c11244e.f41099c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11244e.f41099c = i10 - Integer.MIN_VALUE;
            } else {
                c11244e = new C11244e(continuation);
            }
        } else {
            c11244e = new C11244e(continuation);
        }
        Object objM29616a = c11244e.f41097a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11244e.f41099c;
        String strUrlWithParams = null;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            AbstractC23310c.a request2 = getRequest(str);
            if (request2 != null) {
                C23309b c23309bM29618a = request2.m29618a();
                c11244e.f41099c = 1;
                objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c11244e);
                if (objM29616a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                c23313f = null;
            }
            if (c23313f != null) {
                response = c23313f.f77956b;
            } else {
                response = null;
            }
            if (response != null) {
                if (c23313f != null && (request = c23313f.f77955a) != null) {
                    strUrlWithParams = request.urlWithParams();
                }
                response.setRequestUrl(strUrlWithParams);
            }
            return response;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objM29616a);
        c23313f = (C23313f) objM29616a;
        if (c23313f != null) {
            response = c23313f.f77956b;
        } else {
            response = null;
        }
        if (response != null) {
            if (c23313f != null) {
                strUrlWithParams = request.urlWithParams();
            }
            response.setRequestUrl(strUrlWithParams);
        }
        return response;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getJSParameter(String js) {
        return C1732w.m2970B(C1732w.m2970B(js, "\\", "\\\\"), "'", "\\'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initiateRequest(String integrityToken) {
        if (integrityToken != null) {
            ((C19494s) C0767v.m1394e().f65950p.getValue()).getClass();
            C0767v.m1394e().m26795g().setKey("appIntegrityToken", integrityToken);
        }
        C11248i c11248i = new C11248i(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c11248i), null, new C11249j(null), 2);
    }

    public static /* synthetic */ void initiateRequest$default(WebViewModel webViewModel, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initiateRequest");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        webViewModel.initiateRequest(str);
    }

    private final void releaseWebView() {
        C1577e c1577e = this.webView;
        if (c1577e != null) {
            c1577e.removeJavascriptInterface("iTunes");
            c1577e.loadUrl("about:blank");
            c1577e.setCustomWebChromeClient(null);
            c1577e.setCustomWebViewClient(null);
            c1577e.setTag(null);
            c1577e.clearHistory();
            c1577e.removeAllViews();
            c1577e.destroy();
            this.webView = null;
        }
        toString();
    }

    public final void checkCarrierStatus(ComponentCallbacksC9028o fragment, String carrierCallback, boolean isDeeplink, boolean isInternalLink) {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11241b(carrierCallback, this, isDeeplink, isInternalLink, fragment, null), 3);
    }

    public final void checkSubscriptionStatus(boolean forceCheck, String subscriptionCheckCallback) {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11242c(forceCheck, null), 3);
        this.subscriptionCheckCallback = subscriptionCheckCallback;
    }

    public final void clear() {
        onCleared();
    }

    public final void createWebView(Context context) {
        C19981l.m26525g(context, "context");
        this.webView = new C1577e(context);
    }

    public final void doRequestAfterInitData() {
        C11245f c11245f = new C11245f(InterfaceC4046D.a.f13735a);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c11245f), null, new C11246g(null), 2);
    }

    public final String getAuthenticationCallback() {
        return this.authenticationCallback;
    }

    public final Bag getBag() {
        return this.bag;
    }

    public final String getBuyCallback() {
        return this.buyCallback;
    }

    public final String getBuyParams() {
        return this.buyParams;
    }

    public final C15597y.c getCarrierStatus() {
        return this.carrierStatus;
    }

    public final String getCipAccountType() {
        return this.cipAccountType;
    }

    public final AbstractC9138H<String> getCipEligibleLiveResult() {
        return this.cipEligibleLiveResult;
    }

    public final Map<String, String> getCookies(boolean updateWithITunesProtocolString, String protocolString) {
        if (updateWithITunesProtocolString && protocolString != null && protocolString.length() != 0) {
            Response response = new Response();
            byte[] bytes = protocolString.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            response.setBody(bytes);
            for (Pair<String, Object> pair : response.headersIncludingBodyEmbedded().getEntries()) {
                Object second = pair.getSecond();
                String str = second instanceof String ? (String) second : null;
                if (str != null) {
                    this.cookies.put(pair.getFirst(), str);
                }
            }
        }
        return this.cookies;
    }

    public final Bundle getCreateButtonForUrl(String url) {
        C19981l.m26525g(url, "url");
        return this.originalUrlToCreateBtn.get(url);
    }

    public final ITunes.JSButtons getCurrentUpButton() {
        return this.currentUpButton;
    }

    public final String getCurrentlyLoadedUrl() {
        return this.currentlyLoadedUrl;
    }

    public final String getExternalUrl() {
        return this.externalUrl;
    }

    public final Bundle getHttpRequestResumeBundle() {
        return this.httpRequestResumeBundle;
    }

    public final ITunes getITunes() {
        return this.iTunes;
    }

    public final SingleLiveEventObservable<Boolean> getLoaderLiveData() {
        return this.loaderLiveData;
    }

    public final MusicStatus getMusicStatus() {
        return this.musicStatus;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final String getPassword() {
        return this.password;
    }

    public final SingleLiveEventObservable<String> getPostJsLiveData() {
        return this.postJsLiveData;
    }

    public final String getReason() {
        return this.reason;
    }

    public final Bundle getRemoveButtonForUrl(String url) {
        if (url != null) {
            return this.originalUrlToRemoveBtn.get(url);
        }
        return null;
    }

    public AbstractC23310c.a getRequest(String requestUrl) {
        if (requestUrl == null) {
            return null;
        }
        AbstractC23310c.a aVar = new AbstractC23310c.a();
        String str = this.url;
        if (str != null) {
            requestUrl = str;
        }
        aVar.m29623f(requestUrl);
        aVar.m29622e(Request.Method.GET);
        aVar.f77943j.followRedirects(false);
        return aVar;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    public final void getStorePlatformData(String adamId, String callback) {
        C19981l.m26525g(adamId, "adamId");
        C19981l.m26525g(callback, "callback");
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11247h(C0354c.m568l(adamId), adamId, this, callback, null), 3);
    }

    public final String getSubscriptionCheckCallback() {
        return this.subscriptionCheckCallback;
    }

    public final SubscriptionStatus getSubscriptionStatus() {
        return this.subscriptionStatus;
    }

    public final ComponentCallbacksC9028o getTargetFragment() {
        return this.targetFragment;
    }

    public final Bundle getToolbarBundle() {
        Objects.toString(this.toolbarBundle);
        return this.toolbarBundle;
    }

    public final String getUrl() {
        return this.url;
    }

    public String getUrlFromParams(Bag bag) {
        String path;
        String str;
        String strM19363g;
        Context context;
        if (bag == null) {
            return null;
        }
        new C15502J0();
        if (this.bagKey != null) {
            C1577e c1577e = this.webView;
            if (c1577e != null && (context = c1577e.getContext()) != null) {
                context.getApplicationContext();
            }
            String str2 = this.bagKey;
            HashMap<String, String> map = this.params;
            if (str2.equals("korAgeVerificationUrl") || str2.equals("forgottenPassword")) {
                strM19363g = C15502J0.m19363g(bag.urlFromPath(new String[]{str2}), map);
            } else {
                String str3 = (String) bag.valueFromPath((Object) null, new String[]{"financeApp", "urlPath", "musicDeeplinks", str2});
                if (str3 == null) {
                    str3 = (String) bag.valueFromPath((Object) null, new String[]{"financeApp", "urlPath", "musicInternal", str2});
                }
                if (str3 == null && str2.equals("contextualUpsell")) {
                    str3 = "contextualUpsell";
                }
                strM19363g = C15502J0.m19363g(bag.urlFromPath(new String[]{"financeApp", "baseUrl"}) + str3, map);
            }
            this.url = strM19363g;
        } else {
            String str4 = this.url;
            if (str4 != null) {
                Uri uri = Uri.parse(str4);
                if (uri != null && (path = uri.getPath()) != null && C1708A.m2849F(path, "subscription/link", false) && (str = this.url) != null && C1708A.m2849F(str, "https://music.apple.com/", false)) {
                    String strUrlFromKey = bag.urlFromKey("commerceAppBaseUrl");
                    String str5 = this.url;
                    if (strUrlFromKey != null) {
                        this.url = str5 != null ? C1732w.m2970B(str5, "https://music.apple.com/", strUrlFromKey) : null;
                    }
                    if ("carrier".equalsIgnoreCase(uri.getQueryParameter("ch")) || uri.getQueryParameter(MVPDLinkQueryParameters.TOKEN) != null) {
                        this.cipAccountType = "cipCarrier";
                    }
                }
                this.url = C15502J0.m19363g(this.url, this.params);
            }
        }
        return this.url;
    }

    public final SingleLiveEventObservable<C11590T0<?>> getUrlRequestLiveData() {
        return this.urlRequestLiveData;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final Bundle getWaitForLatestSubStatusToCloseBundle() {
        return this.waitForLatestSubStatusToCloseBundle;
    }

    public final C1577e getWebView() {
        return this.webView;
    }

    public final void initITunes(String url, StoreEventsListener listener) {
        C19981l.m26525g(url, "url");
        ITunes iTunes = new ITunes(url, listener);
        this.iTunes = iTunes;
        iTunes.setStoreLocString(this.storeLocString);
        String str = this.playItemStorePlatformData;
        if (str != null) {
            iTunes.setStorePlatformData(str);
        }
        String str2 = this.currentTab;
        if (str2 != null) {
            iTunes.setCurrentTab(str2);
        }
        String str3 = this.reason;
        if (str3 != null) {
            iTunes.setReason(str3);
        }
        String str4 = this.originalUrl;
        if (str4 != null) {
            iTunes.setOriginalUrl(str4);
        }
        String str5 = this.subscriptionOffersString;
        if (str5 != null) {
            iTunes.setSubscriptionOffers(str5);
        }
        Bag bag = this.bag;
        if (bag != null) {
            iTunes.setBag(bag);
        }
        iTunes.init();
        C1577e c1577e = this.webView;
        if (c1577e != null) {
            c1577e.addJavascriptInterface(iTunes, "iTunes");
        }
    }

    /* JADX INFO: renamed from: isAccountCreated, reason: from getter */
    public final boolean getIsAccountCreated() {
        return this.isAccountCreated;
    }

    /* JADX INFO: renamed from: isCarrierDoubled, reason: from getter */
    public final boolean getIsCarrierDoubled() {
        return this.isCarrierDoubled;
    }

    /* JADX INFO: renamed from: isCarrierDoubledExternal, reason: from getter */
    public final boolean getIsCarrierDoubledExternal() {
        return this.isCarrierDoubledExternal;
    }

    /* JADX INFO: renamed from: isCarrierLinked, reason: from getter */
    public final boolean getIsCarrierLinked() {
        return this.isCarrierLinked;
    }

    /* JADX INFO: renamed from: isIntegrityVerificationNeeded, reason: from getter */
    public boolean getIsIntegrityVerificationNeeded() {
        return this.isIntegrityVerificationNeeded;
    }

    /* JADX INFO: renamed from: isPurchaseWasInProcess, reason: from getter */
    public final boolean getIsPurchaseWasInProcess() {
        return this.isPurchaseWasInProcess;
    }

    /* JADX INFO: renamed from: isSubscriptionWasSuccess, reason: from getter */
    public final boolean getIsSubscriptionWasSuccess() {
        return this.isSubscriptionWasSuccess;
    }

    public final void makeHttpRequest(Bundle bundle) {
        C19981l.m26525g(bundle, "bundle");
        String string = bundle.getString("key_url", null);
        String string2 = bundle.getString("key_data", null);
        String string3 = bundle.getString("key_method", null);
        String string4 = bundle.getString("key_string_callback", null);
        AbstractC23310c.a aVar = new AbstractC23310c.a();
        C19981l.m26522d(string);
        aVar.m29623f(string);
        if (C19981l.m26521c(string3, "POST")) {
            aVar.m29622e(Request.Method.POST);
            if (string2 != null) {
                String string5 = bundle.getString("key_post_method_type", null);
                if (string5 == null || !C1732w.m2973E(string5, AppleHeaderName.ContentTypeApplicationJson, true)) {
                    byte[] bytes = string2.getBytes(C1711b.f5563b);
                    C19981l.m26524f(bytes, "getBytes(...)");
                    aVar.m29619b(bytes);
                    if (string5 == null) {
                        string5 = "application/x-www-form-urlencoded; charset=UTF-8";
                    }
                    aVar.m29620c("Content-Type", string5);
                } else {
                    byte[] bytes2 = string2.getBytes(C1711b.f5563b);
                    C19981l.m26524f(bytes2, "getBytes(...)");
                    aVar.m29619b(bytes2);
                    aVar.m29620c("Content-Type", string5);
                }
            }
        } else if (C19981l.m26521c(string3, "HEAD")) {
            aVar.m29622e(Request.Method.Head);
        } else {
            aVar.m29622e(Request.Method.GET);
        }
        Context applicationContext = getApplication().getApplicationContext();
        C19981l.m26524f(applicationContext, "getApplicationContext(...)");
        if (C15564i.m19439v(applicationContext)) {
            aVar.m29620c("x-android-apple-music-source", "GooglePlay");
        }
        C11250k c11250k = new C11250k(this, bundle, string4);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c11250k), null, new C11251l(aVar, string4, this, null), 2);
    }

    public final void mapOriginalUrlToCreateBtn(String originalUrl, Bundle createBtn) {
        C19981l.m26525g(originalUrl, "originalUrl");
        C19981l.m26525g(createBtn, "createBtn");
        this.originalUrlToCreateBtn.put(originalUrl, createBtn);
    }

    public final void mapOriginalUrlToRemoveBtn(String originalUrl, Bundle removeBtn) {
        C19981l.m26525g(originalUrl, "originalUrl");
        C19981l.m26525g(removeBtn, "removeBtn");
        this.originalUrlToRemoveBtn.put(originalUrl, removeBtn);
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        releaseWebView();
        if (this.bag != null) {
            this.bag = null;
        }
    }

    public final void onPageClosed() {
        C15597y c15597y = this.carrierHandler;
        if (c15597y != null) {
            Context context = c15597y.f52849d;
            if (context != null) {
                try {
                    context.unregisterReceiver(null);
                } catch (Exception unused) {
                }
            }
            c15597y.f52848c = null;
        }
    }

    public void populateParamsFromBundle(Bundle extras) {
        C19981l.m26525g(extras, "extras");
        if (extras.containsKey("url")) {
            this.url = extras.getString("url");
        }
        if (extras.containsKey("bag_key")) {
            this.bagKey = extras.getString("bag_key");
        }
        if (extras.containsKey("page_context")) {
            this.pageContext = extras.getString("page_context");
        }
        if (extras.containsKey("page_type")) {
            this.pageType = extras.getString("page_type");
        }
        if (extras.containsKey("request_params")) {
            Serializable serializable = extras.getSerializable("request_params");
            this.params = serializable instanceof HashMap ? (HashMap) serializable : null;
        }
        if (extras.containsKey("platform_data")) {
            this.playItemStorePlatformData = extras.getString("platform_data");
        }
        if (extras.containsKey("current_tab")) {
            this.currentTab = extras.getString("current_tab");
        }
        if (extras.containsKey("reason")) {
            this.reason = extras.getString("reason");
        }
        if (extras.containsKey("original_url")) {
            this.originalUrl = extras.getString("original_url");
        }
        if (extras.containsKey("fragment_requestcode")) {
            this.requestCode = extras.getInt("fragment_requestcode");
        }
        if (extras.containsKey("sdk_app_package")) {
            this.referrerPackage = extras.getString("sdk_app_package");
        }
    }

    public final void postJs(String js) {
        C19981l.m26525g(js, "js");
        this.postJsLiveData.postValue(js);
    }

    public final void setAccountCreated(boolean z10) {
        this.isAccountCreated = z10;
    }

    public final void setAuthenticationCallback(String str) {
        this.authenticationCallback = str;
    }

    public final void setBag(Bag bag) {
        this.bag = bag;
    }

    public final void setBuyCallback(String str) {
        this.buyCallback = str;
    }

    public final void setBuyParams(String str) {
        this.buyParams = str;
    }

    public final void setCarrierBundlePhoneNumber(String phoneNumber) {
        C11241b.b bVar;
        Objects.toString(this.carrierHandler);
        C15597y c15597y = this.carrierHandler;
        if (c15597y == null || (bVar = c15597y.f52848c) == null) {
            return;
        }
        bVar.m15628a(phoneNumber);
    }

    public final void setCarrierDoubled(boolean z10) {
        this.isCarrierDoubled = z10;
    }

    public final void setCarrierDoubledExternal(boolean z10) {
        this.isCarrierDoubledExternal = z10;
    }

    public final void setCarrierLinked(boolean z10) {
        this.isCarrierLinked = z10;
    }

    public final void setCarrierStatus(C15597y.c cVar) {
        this.carrierStatus = cVar;
    }

    public final void setCipAccountType(String str) {
        this.cipAccountType = str;
    }

    public final void setCookies(HashMap<String, String> cookies) {
        C19981l.m26525g(cookies, "cookies");
        this.cookies = cookies;
    }

    public final void setCurrentUpButton(ITunes.JSButtons jSButtons) {
        this.currentUpButton = jSButtons;
    }

    public final void setCurrentlyLoadedUrl(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.currentlyLoadedUrl = str;
    }

    public final void setExternalUrl(String str) {
        this.externalUrl = str;
    }

    public final void setHttpRequestResumeBundle(Bundle bundle) {
        this.httpRequestResumeBundle = bundle;
    }

    public final void setITunes(ITunes iTunes) {
        this.iTunes = iTunes;
    }

    public final void setIsNativeBuyFlow(boolean isNativeBuyFlow) {
        this.isNativeBuyFlow = isNativeBuyFlow;
    }

    public final void setMusicStatus(MusicStatus musicStatus) {
        this.musicStatus = musicStatus;
    }

    public final void setPageType(String str) {
        this.pageType = str;
    }

    public final void setPassword(String str) {
        this.password = str;
    }

    public final void setPurchaseWasInProcess(boolean z10) {
        this.isPurchaseWasInProcess = z10;
    }

    public final void setReason(String str) {
        this.reason = str;
    }

    public final void setRequestCode(int i10) {
        this.requestCode = i10;
    }

    public final void setSubscriptionCheckCallback(String str) {
        this.subscriptionCheckCallback = str;
    }

    public final void setSubscriptionOffersString(String subscriptionOffersString) {
        this.subscriptionOffersString = subscriptionOffersString;
    }

    public final void setSubscriptionStatus(SubscriptionStatus subscriptionStatus) {
        this.subscriptionStatus = subscriptionStatus;
    }

    public final void setSubscriptionWasSuccess(boolean z10) {
        this.isSubscriptionWasSuccess = z10;
    }

    public final void setTargetFragment(ComponentCallbacksC9028o componentCallbacksC9028o) {
        this.targetFragment = componentCallbacksC9028o;
    }

    public final void setToolbarBundle(Bundle bundle) {
        Objects.toString(bundle);
        this.toolbarBundle = bundle;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }

    public final void setWaitForLatestSubStatusToCloseBundle(Bundle bundle) {
        this.waitForLatestSubStatusToCloseBundle = bundle;
    }

    /* JADX INFO: renamed from: shouldUpdateButtonsOnPageFinished, reason: from getter */
    public final boolean getUpdateJSButtons() {
        return this.updateJSButtons;
    }

    public final void signOut(InterfaceC21222a<Unit> onSignOut) {
        C19981l.m26525g(onSignOut, "onSignOut");
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11252m(onSignOut, null), 3);
    }

    public final void startListeningForSMS() {
        C15597y c15597y = this.carrierHandler;
        if (c15597y != null) {
            c15597y.m19493g();
        }
    }

    public final void updateButtonsOnPageFinished(boolean update) {
        this.updateJSButtons = update;
    }

    public final void updateITunesListener(StoreEventsListener listener) {
        ITunes iTunes = this.iTunes;
        if (iTunes != null) {
            iTunes.updateStoreEventsListener(listener);
            C1577e c1577e = this.webView;
            if (c1577e != null) {
                c1577e.addJavascriptInterface(iTunes, "iTunes");
            }
        }
    }
}

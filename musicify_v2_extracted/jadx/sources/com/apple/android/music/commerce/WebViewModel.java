package com.apple.android.music.commerce;

import D1.v;
import Gj.A;
import Gj.C1150b;
import Gj.w;
import H1.n;
import I3.C1302x;
import J3.C1344j;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.n0;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.H;
import androidx.lifecycle.c0;
import com.apple.android.music.commerce.jsinterface.ITunes;
import com.apple.android.music.commerce.jsinterface.helper.Telephony;
import com.apple.android.music.commerce.jsinterface.listener.StoreEventsListener;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.model.BaseStorePlatformResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.serialization.GsonFactory;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.utils.C;
import com.apple.android.music.utils.C4141c;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4184y;
import com.apple.android.music.utils.C4186z;
import com.apple.android.music.utils.J0;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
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
import p020ai.InterfaceC2824d;
import p020ai.r;
import p042bi.y;
import p129fi.a;
import p202ja.a1;
import p202ja.c1;
import p203jb.s;
import p242la.C5335f0;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 þ\u00012\u00020\u0001:\u0002ÿ\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010 \u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u001d\u0010$\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000f¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u000f¢\u0006\u0004\b'\u0010\u0019J\u0015\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u000b¢\u0006\u0004\b)\u0010\u000eJ\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010+J\u001b\u0010.\u001a\u0004\u0018\u00010\u000f2\b\u0010-\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b.\u0010/J\u001b\u00102\u001a\u0004\u0018\u0001012\b\u00100\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\b¢\u0006\u0004\b4\u0010+J\r\u00105\u001a\u00020\b¢\u0006\u0004\b5\u0010+J\u000f\u00106\u001a\u00020\bH\u0014¢\u0006\u0004\b6\u0010+J\r\u00107\u001a\u00020\b¢\u0006\u0004\b7\u0010+J\u0017\u00108\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020\u000b¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\u000b¢\u0006\u0004\b?\u0010=J\u0019\u0010@\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b@\u00109J1\u0010D\u001a\u00020\b2\"\u0010C\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`B¢\u0006\u0004\bD\u0010EJ+\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0H2\u0006\u0010F\u001a\u00020\u001d2\b\u0010G\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bL\u0010\u0019J\u0015\u0010N\u001a\u00020\b2\u0006\u0010M\u001a\u00020\u001d¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u001d¢\u0006\u0004\bP\u0010QJ\u0015\u0010S\u001a\u00020\b2\u0006\u0010R\u001a\u00020\u001d¢\u0006\u0004\bS\u0010OJ!\u0010V\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u001d2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bV\u0010WJ\u001b\u0010Z\u001a\u00020\b2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\b0X¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\\\u0010]J&\u0010`\u001a\u00020\b2\u0014\u0010_\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\b0^H\u0082@¢\u0006\u0004\b`\u0010aJ\u001b\u0010c\u001a\u00020\b2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bc\u0010\u0019J\u001c\u0010e\u001a\u0004\u0018\u00010d2\b\u00100\u001a\u0004\u0018\u00010\u000fH\u0082@¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\bH\u0002¢\u0006\u0004\bg\u0010+R$\u0010h\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010\u000eR$\u0010U\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010\u0019R\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020\u000f0q8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR!\u0010w\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030v0q8\u0006¢\u0006\f\n\u0004\bw\u0010s\u001a\u0004\bx\u0010uR\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020\u001d0q8\u0006¢\u0006\f\n\u0004\by\u0010s\u001a\u0004\bz\u0010uR\u001f\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0{8\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR5\u0010\u0080\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b`B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R5\u0010\u0082\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b`B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0081\u0001R\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010mR9\u0010\u0084\u0001\u001a\"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010Aj\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u0001`B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0081\u0001R\u0019\u0010\u0085\u0001\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R,\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001a\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010mR\u0018\u0010:\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010mR\u0018\u0010K\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010mR\u001a\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010mR3\u0010C\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0Aj\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f`B8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bC\u0010\u0081\u0001R%\u0010\u0090\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001a\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010mR\u0017\u0010R\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bR\u0010\u0086\u0001R0\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0093\u00012\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001e\u0010\u0099\u0001\u001a\u00020\u001d8\u0014X\u0094D¢\u0006\u000f\n\u0006\b\u0099\u0001\u0010\u0086\u0001\u001a\u0005\b\u0099\u0001\u0010QR+\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R(\u0010§\u0001\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b§\u0001\u0010i\u001a\u0005\b¨\u0001\u0010k\"\u0005\b©\u0001\u0010\u000eR,\u0010«\u0001\u001a\u0005\u0018\u00010ª\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R&\u0010±\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b±\u0001\u0010m\u001a\u0005\b²\u0001\u0010o\"\u0005\b³\u0001\u0010\u0019R'\u0010´\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b´\u0001\u0010\u0086\u0001\u001a\u0005\b´\u0001\u0010Q\"\u0005\bµ\u0001\u0010OR'\u0010¶\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¶\u0001\u0010\u0086\u0001\u001a\u0005\b¶\u0001\u0010Q\"\u0005\b·\u0001\u0010OR'\u0010¸\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b¸\u0001\u0010\u0086\u0001\u001a\u0005\b¸\u0001\u0010Q\"\u0005\b¹\u0001\u0010OR'\u0010º\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bº\u0001\u0010\u0086\u0001\u001a\u0005\bº\u0001\u0010Q\"\u0005\b»\u0001\u0010OR,\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R(\u0010Ã\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÃ\u0001\u0010m\u001a\u0005\bÄ\u0001\u0010o\"\u0005\bÅ\u0001\u0010\u0019R(\u0010Æ\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÆ\u0001\u0010m\u001a\u0005\bÇ\u0001\u0010o\"\u0005\bÈ\u0001\u0010\u0019R)\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b-\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R&\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0010\u0010m\u001a\u0005\bÎ\u0001\u0010o\"\u0005\bÏ\u0001\u0010\u0019R(\u0010Ð\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÐ\u0001\u0010m\u001a\u0005\bÑ\u0001\u0010o\"\u0005\bÒ\u0001\u0010\u0019R'\u0010Ó\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÓ\u0001\u0010\u0086\u0001\u001a\u0005\bÓ\u0001\u0010Q\"\u0005\bÔ\u0001\u0010OR(\u0010Õ\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÕ\u0001\u0010m\u001a\u0005\bÖ\u0001\u0010o\"\u0005\b×\u0001\u0010\u0019R(\u0010Ø\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bØ\u0001\u0010m\u001a\u0005\bÙ\u0001\u0010o\"\u0005\bÚ\u0001\u0010\u0019R(\u0010Û\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÛ\u0001\u0010m\u001a\u0005\bÜ\u0001\u0010o\"\u0005\bÝ\u0001\u0010\u0019R(\u0010Þ\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÞ\u0001\u0010m\u001a\u0005\bß\u0001\u0010o\"\u0005\bà\u0001\u0010\u0019R(\u0010á\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bá\u0001\u0010m\u001a\u0005\bâ\u0001\u0010o\"\u0005\bã\u0001\u0010\u0019R,\u0010å\u0001\u001a\u0005\u0018\u00010ä\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001\"\u0006\bé\u0001\u0010ê\u0001R,\u0010ì\u0001\u001a\u0005\u0018\u00010ë\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bì\u0001\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001\"\u0006\bð\u0001\u0010ñ\u0001R2\u0010ò\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u000e¢\u0006\u0015\n\u0005\bò\u0001\u0010i\u001a\u0005\bó\u0001\u0010k\"\u0005\bô\u0001\u0010\u000eR'\u0010õ\u0001\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bõ\u0001\u0010\u0086\u0001\u001a\u0005\bõ\u0001\u0010Q\"\u0005\bö\u0001\u0010OR\u001a\u0010÷\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0007\n\u0005\b÷\u0001\u0010mR(\u0010ø\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bø\u0001\u0010m\u001a\u0005\bù\u0001\u0010o\"\u0005\bú\u0001\u0010\u0019R\u001c\u0010ü\u0001\u001a\u0005\u0018\u00010û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001¨\u0006\u0080\u0002"}, d2 = {"Lcom/apple/android/music/commerce/WebViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Landroid/content/Context;", "context", "", "createWebView", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "extras", "populateParamsFromBundle", "(Landroid/os/Bundle;)V", "", "url", "Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;", "listener", "initITunes", "(Ljava/lang/String;Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V", "updateITunesListener", "(Lcom/apple/android/music/commerce/jsinterface/listener/StoreEventsListener;)V", "phoneNumber", "setCarrierBundlePhoneNumber", "(Ljava/lang/String;)V", "Landroidx/fragment/app/o;", "fragment", "carrierCallback", "", "isDeeplink", "isInternalLink", "checkCarrierStatus", "(Landroidx/fragment/app/o;Ljava/lang/String;ZZ)V", "adamId", "callback", "getStorePlatformData", "(Ljava/lang/String;Ljava/lang/String;)V", "js", "postJs", "bundle", "makeHttpRequest", "doRequestAfterInitData", "()V", "Lcom/apple/android/music/storeapi/model/Bag;", "bag", "getUrlFromParams", "(Lcom/apple/android/music/storeapi/model/Bag;)Ljava/lang/String;", "requestUrl", "Ltb/c$a;", "getRequest", "(Ljava/lang/String;)Ltb/c$a;", "onPageClosed", "clear", "onCleared", "startListeningForSMS", "getCreateButtonForUrl", "(Ljava/lang/String;)Landroid/os/Bundle;", "originalUrl", "createBtn", "mapOriginalUrlToCreateBtn", "(Ljava/lang/String;Landroid/os/Bundle;)V", "removeBtn", "mapOriginalUrlToRemoveBtn", "getRemoveButtonForUrl", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", AccountProperties.Cookies, "setCookies", "(Ljava/util/HashMap;)V", "updateWithITunesProtocolString", "protocolString", "", "getCookies", "(ZLjava/lang/String;)Ljava/util/Map;", "subscriptionOffersString", "setSubscriptionOffersString", "update", "updateButtonsOnPageFinished", "(Z)V", "shouldUpdateButtonsOnPageFinished", "()Z", "isNativeBuyFlow", "setIsNativeBuyFlow", "forceCheck", "subscriptionCheckCallback", "checkSubscriptionStatus", "(ZLjava/lang/String;)V", "Lkotlin/Function0;", "onSignOut", "signOut", "(Loi/a;)V", "getJSParameter", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "onTokenReceived", "createIntegrityToken", "(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "integrityToken", "initiateRequest", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "createMainRequest", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "releaseWebView", "waitForLatestSubStatusToCloseBundle", "Landroid/os/Bundle;", "getWaitForLatestSubStatusToCloseBundle", "()Landroid/os/Bundle;", "setWaitForLatestSubStatusToCloseBundle", "Ljava/lang/String;", "getSubscriptionCheckCallback", "()Ljava/lang/String;", "setSubscriptionCheckCallback", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "postJsLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getPostJsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/common/T0;", "urlRequestLiveData", "getUrlRequestLiveData", "loaderLiveData", "getLoaderLiveData", "Landroidx/lifecycle/H;", "cipEligibleLiveResult", "Landroidx/lifecycle/H;", "getCipEligibleLiveResult", "()Landroidx/lifecycle/H;", "originalUrlToRemoveBtn", "Ljava/util/HashMap;", "originalUrlToCreateBtn", "bagKey", "params", "updateJSButtons", "Z", "Lcom/apple/android/music/commerce/jsinterface/ITunes;", "iTunes", "Lcom/apple/android/music/commerce/jsinterface/ITunes;", "getITunes", "()Lcom/apple/android/music/commerce/jsinterface/ITunes;", "setITunes", "(Lcom/apple/android/music/commerce/jsinterface/ITunes;)V", "playItemStorePlatformData", "currentTab", "storeLocString", "Ljava/util/Map;", Event.PAGE_CONTEXT, "LG7/e;", "value", "webView", "LG7/e;", "getWebView", "()LG7/e;", "isIntegrityVerificationNeeded", "targetFragment", "Landroidx/fragment/app/o;", "getTargetFragment", "()Landroidx/fragment/app/o;", "setTargetFragment", "(Landroidx/fragment/app/o;)V", "", "requestCode", "I", "getRequestCode", "()I", "setRequestCode", "(I)V", "httpRequestResumeBundle", "getHttpRequestResumeBundle", "setHttpRequestResumeBundle", "Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;", "currentUpButton", "Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;", "getCurrentUpButton", "()Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;", "setCurrentUpButton", "(Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;)V", "currentlyLoadedUrl", "getCurrentlyLoadedUrl", "setCurrentlyLoadedUrl", "isPurchaseWasInProcess", "setPurchaseWasInProcess", "isCarrierLinked", "setCarrierLinked", "isCarrierDoubled", "setCarrierDoubled", "isCarrierDoubledExternal", "setCarrierDoubledExternal", "Lcom/apple/android/music/utils/y$c;", "carrierStatus", "Lcom/apple/android/music/utils/y$c;", "getCarrierStatus", "()Lcom/apple/android/music/utils/y$c;", "setCarrierStatus", "(Lcom/apple/android/music/utils/y$c;)V", "externalUrl", "getExternalUrl", "setExternalUrl", "reason", "getReason", "setReason", "Lcom/apple/android/music/storeapi/model/Bag;", "getBag", "()Lcom/apple/android/music/storeapi/model/Bag;", "setBag", "(Lcom/apple/android/music/storeapi/model/Bag;)V", "getUrl", "setUrl", Event.PAGE_TYPE, "getPageType", "setPageType", "isSubscriptionWasSuccess", "setSubscriptionWasSuccess", "userName", "getUserName", "setUserName", "password", "getPassword", "setPassword", "authenticationCallback", "getAuthenticationCallback", "setAuthenticationCallback", "buyCallback", "getBuyCallback", "setBuyCallback", "buyParams", "getBuyParams", "setBuyParams", "Lcom/apple/android/music/model/subscription/MusicStatus;", "musicStatus", "Lcom/apple/android/music/model/subscription/MusicStatus;", "getMusicStatus", "()Lcom/apple/android/music/model/subscription/MusicStatus;", "setMusicStatus", "(Lcom/apple/android/music/model/subscription/MusicStatus;)V", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "subscriptionStatus", "Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "getSubscriptionStatus", "()Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;", "setSubscriptionStatus", "(Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;)V", "toolbarBundle", "getToolbarBundle", "setToolbarBundle", "isAccountCreated", "setAccountCreated", "referrerPackage", "cipAccountType", "getCipAccountType", "setCipAccountType", "Lcom/apple/android/music/utils/y;", "carrierHandler", "Lcom/apple/android/music/utils/y;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class WebViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "WebViewModel";
    private static ITunes.CarrierWrapper carrierWrapper;
    private String authenticationCallback;
    private Bag bag;
    private String bagKey;
    private String buyCallback;
    private String buyParams;
    private C4184y carrierHandler;
    private C4184y.c carrierStatus;
    private String cipAccountType;
    private final H<String> cipEligibleLiveResult;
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
    private ComponentCallbacksC2867o targetFragment;
    private Bundle toolbarBundle;
    private boolean updateJSButtons;
    private String url;
    private final SingleLiveEventObservable<T0<?>> urlRequestLiveData;
    private String userName;
    private Bundle waitForLatestSubStatusToCloseBundle;
    private G7.e webView;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$checkCarrierStatus$1", f = "WebViewModel.kt", l = {BR.isHidden}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f39903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ WebViewModel f39904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f39905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f39906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ ComponentCallbacksC2867o f39907f;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ WebViewModel f39908a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f39909b;

            public a(WebViewModel webViewModel, String str) {
                this.f39908a = webViewModel;
                this.f39909b = str;
            }

            public final void a(C4184y.c cVar, String str, boolean z10, String str2, String str3) {
                WebViewModel webViewModel = this.f39908a;
                webViewModel.setCarrierStatus(cVar);
                String unused = WebViewModel.TAG;
                Objects.toString(cVar);
                String carrierResponseWrapped = ITunes.getCarrierResponseWrapped(WebViewModel.carrierWrapper, cVar != null ? cVar.name() : null, str, z10, str2, str3);
                String str4 = this.f39909b;
                if (str4 != null) {
                    webViewModel.postJs(C1344j.e("javascript:", str4, "('", carrierResponseWrapped, "');"));
                }
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0474b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ WebViewModel f39910a;

            public C0474b(WebViewModel webViewModel) {
                this.f39910a = webViewModel;
            }

            public final void a(String str) {
                Telephony telephony;
                if (str == null) {
                    str = "";
                }
                WebViewModel webViewModel = this.f39910a;
                ITunes iTunes = webViewModel.getITunes();
                if (iTunes != null && (telephony = iTunes.getTelephony()) != null) {
                    telephony.setPhoneNumber(str);
                }
                webViewModel.postJs("javascript:Android.carrierPhoneNumberRequestFinished('" + str + "');");
            }

            public final void b(String str) {
                if (str == null) {
                    str = "";
                }
                this.f39910a.postJs(F9.j.c("javascript:Android.carrierSMSListenerFinished('", str, "');"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, WebViewModel webViewModel, boolean z10, boolean z11, ComponentCallbacksC2867o componentCallbacksC2867o, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f39903b = str;
            this.f39904c = webViewModel;
            this.f39905d = z10;
            this.f39906e = z11;
            this.f39907f = componentCallbacksC2867o;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f39903b, this.f39904c, this.f39905d, this.f39906e, this.f39907f, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String strSubstring;
            String strSubstring2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39902a;
            if (i10 == 0) {
                r.b(obj);
                Qb.a aVar2 = Qb.a.f15781a;
                this.f39902a = 1;
                obj = Qb.a.d(aVar2, false, this, 3);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            SubscriptionStatus subscriptionStatus = (SubscriptionStatus) obj;
            WebViewModel webViewModel = this.f39904c;
            String str = this.f39903b;
            if (subscriptionStatus != null) {
                String unused = WebViewModel.TAG;
                subscriptionStatus.toString();
                if (str != null) {
                    WebViewModel.carrierWrapper = new ITunes.CarrierWrapper(ITunes.getSubscriptionWrapper(subscriptionStatus));
                    ITunes.CarrierWrapper carrierWrapper = WebViewModel.carrierWrapper;
                    if (carrierWrapper != null) {
                        carrierWrapper.setFinal(false);
                    }
                    webViewModel.postJs(C1344j.e("javascript:", str, "('", new Gson().toJson(WebViewModel.carrierWrapper), "');"));
                }
                String unused2 = WebViewModel.TAG;
                webViewModel.carrierHandler = new C4184y(this.f39907f, new a(webViewModel, str), new C0474b(webViewModel));
                C4184y c4184y = webViewModel.carrierHandler;
                if (c4184y != null) {
                    boolean z10 = this.f39905d;
                    c4184y.f51469g = z10;
                    if (a1.c() == CarrierStatus.UNDEFINED) {
                        Context context = c4184y.f51466d;
                        String simOperatorName = null;
                        if (C4184y.d.a(context) != null) {
                            String strA = C4184y.d.a(context);
                            kotlin.jvm.internal.l.d(strA);
                            strSubstring = strA.substring(0, 3);
                            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                        } else {
                            strSubstring = null;
                        }
                        if (C4184y.d.a(context) != null) {
                            String strA2 = C4184y.d.a(context);
                            kotlin.jvm.internal.l.d(strA2);
                            strSubstring2 = strA2.substring(3);
                            kotlin.jvm.internal.l.f(strSubstring2, "substring(...)");
                        } else {
                            strSubstring2 = null;
                        }
                        C c10 = new C(c4184y);
                        C0474b c0474b = c4184y.f51465c;
                        if (c0474b != null) {
                            c0474b.f39910a.postJs("javascript:Android.carrierCheckRequestStarted();");
                        }
                        String guid = C5335f0.z().a().a();
                        C4184y.d.b(context);
                        if (C4184y.d.b(context).getSimState() == 5) {
                            C4184y.d.b(context);
                            simOperatorName = C4184y.d.b(context).getSimOperatorName();
                        }
                        kotlin.jvm.internal.l.g(guid, "guid");
                        Mh.m mVarI = new Mh.a(new H7.a(strSubstring, strSubstring2, guid, simOperatorName)).i(p502yh.a.a());
                        C4186z c4186z = new C4186z(z10, this.f39906e, c10, c0474b);
                        D0 d10 = new D0();
                        d10.f40435a = new C1302x(c10, 6);
                        mVarI.j(c4186z, d10.a());
                    } else {
                        O2.e eVar = (O2.e) a1.f60657H.getValue();
                        if (eVar != null) {
                        }
                        c4184y.b();
                    }
                }
            } else {
                String unused3 = WebViewModel.TAG;
                if (str != null) {
                    webViewModel.postJs("javascript:" + str + "(null);");
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$checkSubscriptionStatus$1", f = "WebViewModel.kt", l = {700}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f39912b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f39912b = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f39912b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.f39911a;
            if (i10 == 0) {
                r.b(obj);
                Qb.a aVar2 = Qb.a.f15781a;
                this.f39911a = 1;
                if (Qb.a.d(aVar2, this.f39912b, this, 2) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel", f = "WebViewModel.kt", l = {492}, m = "createIntegrityToken")
    public static final class d extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p308oi.l f39913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f39914b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39916d;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39914b = obj;
            this.f39916d |= Integer.MIN_VALUE;
            return WebViewModel.this.createIntegrityToken(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel", f = "WebViewModel.kt", l = {585}, m = "createMainRequest")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f39917a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39919c;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39917a = obj;
            this.f39919c |= Integer.MIN_VALUE;
            return WebViewModel.this.createMainRequest(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = WebViewModel.TAG;
            th2.getMessage();
            R6.b.f(WebViewModel.TAG, "Error in doRequestAfterInitData " + th2.getMessage(), false);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$doRequestAfterInitData$1", f = "WebViewModel.kt", l = {479, 482}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WebViewModel f39920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f39921b;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebViewModel.this.new g(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0078  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
        
            if (r2.createIntegrityToken(r7, r6) == r0) goto L20;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Exception {
            /*
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f39921b
                com.apple.android.music.commerce.WebViewModel r2 = com.apple.android.music.commerce.WebViewModel.this
                r3 = 0
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L21
                if (r1 == r5) goto L1b
                if (r1 != r4) goto L13
                p020ai.r.b(r7)
                goto L7b
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                com.apple.android.music.commerce.WebViewModel r1 = r6.f39920a
                p020ai.r.b(r7)
                goto L35
            L21:
                p020ai.r.b(r7)
                lb.b r7 = D1.v.e()
                r6.f39920a = r2
                r6.f39921b = r5
                r1 = 3
                java.lang.Object r7 = p243lb.b.b(r7, r3, r6, r1)
                if (r7 != r0) goto L34
                goto L77
            L34:
                r1 = r2
            L35:
                com.apple.android.music.storeapi.model.Bag r7 = (com.apple.android.music.storeapi.model.Bag) r7
                r1.setBag(r7)
                boolean r7 = r2.getIsIntegrityVerificationNeeded()
                if (r7 == 0) goto L78
                android.app.Application r7 = r2.getApplication()
                android.content.Context r7 = r7.getApplicationContext()
                java.lang.String r1 = "getApplicationContext(...)"
                kotlin.jvm.internal.l.f(r7, r1)
                boolean r7 = com.apple.android.music.utils.C4153i.v(r7)
                if (r7 == 0) goto L78
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                r2.getIsIntegrityVerificationNeeded()
                android.app.Application r7 = r2.getApplication()
                android.content.Context r7 = r7.getApplicationContext()
                kotlin.jvm.internal.l.f(r7, r1)
                com.apple.android.music.utils.C4153i.v(r7)
                G7.f r7 = new G7.f
                r1 = 0
                r7.<init>(r2, r1)
                r6.f39920a = r3
                r6.f39921b = r4
                java.lang.Object r6 = com.apple.android.music.commerce.WebViewModel.access$createIntegrityToken(r2, r7, r6)
                if (r6 != r0) goto L7b
            L77:
                return r0
            L78:
                com.apple.android.music.commerce.WebViewModel.initiateRequest$default(r2, r3, r5, r3)
            L7b:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.WebViewModel.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$getStorePlatformData$1", f = "WebViewModel.kt", l = {330}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<String> f39924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f39925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ WebViewModel f39926d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f39927e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(List<String> list, String str, WebViewModel webViewModel, String str2, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f39924b = list;
            this.f39925c = str;
            this.f39926d = webViewModel;
            this.f39927e = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f39924b, this.f39925c, this.f39926d, this.f39927e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws IOException {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.f39923a;
            if (i10 == 0) {
                r.b(obj);
                v.e();
                this.f39923a = 1;
                obj = p516zb.j.b(this.f39924b, LookupType.LOCKUP, this, 12);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Response response = (Response) obj;
            InputStream inputStreamBodyAsInputStream = response != null ? response.bodyAsInputStream() : null;
            if (inputStreamBodyAsInputStream != null) {
                try {
                    Map<String, CollectionItemView> storePlatformData = ((BaseStorePlatformResponse) GsonFactory.createLockupGson().fromJson((Reader) new InputStreamReader(inputStreamBodyAsInputStream, com.google.android.exoplayer2.C.UTF8_NAME), BaseStorePlatformResponse.class)).getStorePlatformData();
                    if (storePlatformData == null) {
                        storePlatformData = y.f36259a;
                    }
                    inputStreamBodyAsInputStream.close();
                    String unused = WebViewModel.TAG;
                    boolean zIsEmpty = storePlatformData.isEmpty();
                    String str = this.f39927e;
                    WebViewModel webViewModel = this.f39926d;
                    if (zIsEmpty) {
                        webViewModel.postJs("javascript:" + str + "('')");
                    } else {
                        String json = new Gson().toJson(storePlatformData.get(this.f39925c));
                        String unused2 = WebViewModel.TAG;
                        webViewModel.postJs(C1344j.e("javascript:", str, "('", json, "')"));
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        Bd.c.g(inputStreamBodyAsInputStream, th2);
                        throw th3;
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WebViewModel f39928a;

        /* JADX WARN: Illegal instructions before constructor call */
        public i(WebViewModel webViewModel) {
            D.a aVar = D.a.f13561a;
            this.f39928a = webViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = WebViewModel.TAG;
            this.f39928a.getUrlRequestLiveData().postValue(new T0<>(U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$initiateRequest$1", f = "WebViewModel.kt", l = {515, 519}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39929a;

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebViewModel.this.new j(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (r6 == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.io.IOException {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f39929a
                com.apple.android.music.commerce.WebViewModel r2 = com.apple.android.music.commerce.WebViewModel.this
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L12
                p020ai.r.b(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)
                goto L2c
            L1e:
                p020ai.r.b(r6)
                com.apple.android.music.utils.I0 r6 = com.apple.android.music.utils.I0.f51136a
                r5.f39929a = r4
                java.lang.Object r6 = r6.i(r5)
                if (r6 != r0) goto L2c
                goto L44
            L2c:
                java.util.Map r6 = (java.util.Map) r6
                com.apple.android.music.commerce.WebViewModel.access$setStoreLocString$p(r2, r6)
                com.apple.android.music.storeapi.model.Bag r6 = r2.getBag()
                java.lang.String r6 = r2.getUrlFromParams(r6)
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                r5.f39929a = r3
                java.lang.Object r6 = com.apple.android.music.commerce.WebViewModel.access$createMainRequest(r2, r6, r5)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                com.apple.android.music.storeapi.modelprivate.Response r6 = (com.apple.android.music.storeapi.modelprivate.Response) r6
                r5 = 0
                if (r6 == 0) goto L5c
                com.apple.android.music.commerce.WebViewModel.access$getTAG$cp()
                com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r2.getUrlRequestLiveData()
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
                r1.<init>(r2, r6, r5)
                r0.postValue(r1)
                goto L6a
            L5c:
                com.apple.android.music.viewmodel.SingleLiveEventObservable r6 = r2.getUrlRequestLiveData()
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r0.<init>(r1, r5, r5)
                r6.postValue(r0)
            L6a:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.WebViewModel.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ WebViewModel f39931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Bundle f39932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f39933c;

        /* JADX WARN: Illegal instructions before constructor call */
        public k(WebViewModel webViewModel, Bundle bundle, String str) {
            D.a aVar = D.a.f13561a;
            this.f39931a = webViewModel;
            this.f39932b = bundle;
            this.f39933c = str;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            Bundle bundle;
            String unused = WebViewModel.TAG;
            WebViewModel webViewModel = this.f39931a;
            webViewModel.getLoaderLiveData().postValue(Boolean.FALSE);
            if (th2 instanceof p400tb.g) {
                int i10 = ((p400tb.g) th2).f76212a;
                if (i10 != 401 && i10 != 403) {
                    String str = "javascript:" + this.f39933c + "('" + th2.getMessage() + "');";
                    String unused2 = WebViewModel.TAG;
                    webViewModel.postJs(str);
                    return;
                }
                String unused3 = WebViewModel.TAG;
                Objects.toString(th2);
                webViewModel.setHttpRequestResumeBundle(this.f39932b);
                if (webViewModel.getCipAccountType() != null) {
                    bundle = new Bundle();
                    String unused4 = WebViewModel.TAG;
                    webViewModel.getCipAccountType();
                    bundle.putString("intent_key_auth_context", webViewModel.getCipAccountType());
                    bundle.putString("url", webViewModel.getUrl());
                } else {
                    bundle = null;
                }
                StoreListener.c(new StoreListener.c(bundle));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$makeHttpRequest$2", f = "WebViewModel.kt", l = {BR.tileUrl}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ tb.c.a f39935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f39936c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ WebViewModel f39937d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(tb.c.a aVar, String str, WebViewModel webViewModel, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f39935b = aVar;
            this.f39936c = str;
            this.f39937d = webViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f39935b, this.f39936c, this.f39937d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((l) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws IOException {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.f39934a;
            if (i10 == 0) {
                r.b(obj);
                p400tb.b bVarA = this.f39935b.a();
                this.f39934a = 1;
                obj = p400tb.c.a(bVarA, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            p400tb.f fVar = (p400tb.f) obj;
            n.i(fVar);
            String unused = WebViewModel.TAG;
            B b10 = fVar.f76211b;
            String strContentType = b10.contentType();
            if (strContentType == null) {
                strContentType = "";
            }
            boolean zF = A.F(strContentType, "xml", false);
            WebViewModel webViewModel = this.f39937d;
            String strE = this.f39936c;
            if (zF) {
                try {
                    Map<String, Object> mapE = Pb.e.e(new ByteArrayInputStream(b10.getBody()));
                    if (mapE.isEmpty()) {
                        strE = "javascript:" + strE + "('');";
                    } else {
                        String json = new Gson().toJson(mapE);
                        kotlin.jvm.internal.l.f(json, "toJson(...)");
                        String strB = w.B(json, "\\n", "\\\\n");
                        String unused2 = WebViewModel.TAG;
                        strE = "javascript:" + strE + "('" + strB + "');";
                    }
                } catch (Exception unused3) {
                    String unused4 = WebViewModel.TAG;
                    strE = "javascript:" + strE + "('');";
                }
            } else {
                strE = C1344j.e("javascript:", strE, "('", webViewModel.getJSParameter(b10.bodyAsString()), "');");
            }
            String unused5 = WebViewModel.TAG;
            webViewModel.postJs(strE);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$signOut$1", f = "WebViewModel.kt", l = {707, 710}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f39939b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$signOut$1$2", f = "WebViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p<P9.a, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p308oi.a<Unit> f39940a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(p308oi.a<Unit> aVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f39940a = aVar;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f39940a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(P9.a aVar, Continuation<? super Unit> continuation) {
                return ((a) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                this.f39940a.invoke();
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC1832g<P9.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ n0 f39941a;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f39942a;

                /* JADX INFO: renamed from: com.apple.android.music.commerce.WebViewModel$m$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.commerce.WebViewModel$signOut$1$invokeSuspend$$inlined$filter$1$2", f = "WebViewModel.kt", l = {50}, m = "emit")
                public static final class C0475a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f39943a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f39944b;

                    public C0475a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f39943a = obj;
                        this.f39944b |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC1833h interfaceC1833h) {
                    this.f39942a = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0475a c0475a;
                    if (continuation instanceof C0475a) {
                        c0475a = (C0475a) continuation;
                        int i10 = c0475a.f39944b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0475a.f39944b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0475a = new C0475a(continuation);
                        }
                    } else {
                        c0475a = new C0475a(continuation);
                    }
                    Object obj2 = c0475a.f39943a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0475a.f39944b;
                    if (i11 == 0) {
                        r.b(obj2);
                        if (((P9.a) obj).f15327a == com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE) {
                            c0475a.f39944b = 1;
                            if (this.f39942a.emit(obj, c0475a) == aVar) {
                                return aVar;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public b(n0 n0Var) {
                this.f39941a = n0Var;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super P9.a> interfaceC1833h, Continuation continuation) {
                Object objCollect = this.f39941a.collect(new a(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p308oi.a<Unit> aVar, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f39939b = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.f39939b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            if (com.apple.android.music.library3.Q0.k(r1, r6, r5) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f39938a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r6)
                goto L47
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L18:
                p020ai.r.b(r6)
                goto L2a
            L1c:
                p020ai.r.b(r6)
                X6.e r6 = X6.e.f25863a
                r5.f39938a = r3
                java.lang.Object r6 = r6.d(r5)
                if (r6 != r0) goto L2a
                goto L46
            L2a:
                P9.f r6 = P9.f.f15333a
                r6.getClass()
                Qj.k0 r6 = P9.f.f15342j
                com.apple.android.music.commerce.WebViewModel$m$b r1 = new com.apple.android.music.commerce.WebViewModel$m$b
                r1.<init>(r6)
                com.apple.android.music.commerce.WebViewModel$m$a r6 = new com.apple.android.music.commerce.WebViewModel$m$a
                oi.a<kotlin.Unit> r3 = r5.f39939b
                r4 = 0
                r6.<init>(r3, r4)
                r5.f39938a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.k(r1, r6, r5)
                if (r5 != r0) goto L47
            L46:
                return r0
            L47:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.WebViewModel.m.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.postJsLiveData = new SingleLiveEventObservable<>();
        this.urlRequestLiveData = new SingleLiveEventObservable<>();
        this.loaderLiveData = new SingleLiveEventObservable<>();
        a1.f60659a.getClass();
        this.cipEligibleLiveResult = C2916n.b(new c1(a1.a()), null, 3);
        this.originalUrlToRemoveBtn = new HashMap<>();
        this.originalUrlToCreateBtn = new HashMap<>();
        this.cookies = new HashMap<>();
        this.storeLocString = y.f36259a;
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
    public final Object createIntegrityToken(p308oi.l<? super String, Unit> lVar, Continuation<? super Unit> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f39916d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f39916d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objA = dVar.f39914b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = dVar.f39916d;
        if (i11 == 0) {
            r.b(objA);
            C4141c c4141c = new C4141c();
            dVar.f39913a = lVar;
            dVar.f39916d = 1;
            objA = c4141c.a(dVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = dVar.f39913a;
            r.b(objA);
        }
        lVar.invoke((String) objA);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object createMainRequest(String str, Continuation<? super Response> continuation) throws IOException {
        e eVar;
        p400tb.f fVar;
        Response response;
        Request request;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f39919c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f39919c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objA = eVar.f39917a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = eVar.f39919c;
        String strUrlWithParams = null;
        if (i11 == 0) {
            r.b(objA);
            tb.c.a request2 = getRequest(str);
            if (request2 != null) {
                p400tb.b bVarA = request2.a();
                eVar.f39919c = 1;
                objA = p400tb.c.a(bVarA, eVar);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                fVar = null;
            }
            if (fVar != null) {
                response = fVar.f76211b;
            } else {
                response = null;
            }
            if (response != null) {
                if (fVar != null && (request = fVar.f76210a) != null) {
                    strUrlWithParams = request.urlWithParams();
                }
                response.setRequestUrl(strUrlWithParams);
            }
            return response;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(objA);
        fVar = (p400tb.f) objA;
        if (fVar != null) {
            response = fVar.f76211b;
        } else {
            response = null;
        }
        if (response != null) {
            if (fVar != null) {
                strUrlWithParams = request.urlWithParams();
            }
            response.setRequestUrl(strUrlWithParams);
        }
        return response;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getJSParameter(String js) {
        return w.B(w.B(js, "\\", "\\\\"), "'", "\\'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initiateRequest(String integrityToken) {
        if (integrityToken != null) {
            ((s) v.e().f64308p.getValue()).getClass();
            v.e().g().setKey("appIntegrityToken", integrityToken);
        }
        i iVar = new i(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(iVar), null, new j(null), 2);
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
        G7.e eVar = this.webView;
        if (eVar != null) {
            eVar.removeJavascriptInterface("iTunes");
            eVar.loadUrl("about:blank");
            eVar.setCustomWebChromeClient(null);
            eVar.setCustomWebViewClient(null);
            eVar.setTag(null);
            eVar.clearHistory();
            eVar.removeAllViews();
            eVar.destroy();
            this.webView = null;
        }
        toString();
    }

    public final void checkCarrierStatus(ComponentCallbacksC2867o fragment, String carrierCallback, boolean isDeeplink, boolean isInternalLink) {
        C1699g.c(c0.a(this), null, null, new b(carrierCallback, this, isDeeplink, isInternalLink, fragment, null), 3);
    }

    public final void checkSubscriptionStatus(boolean forceCheck, String subscriptionCheckCallback) {
        C1699g.c(c0.a(this), null, null, new c(forceCheck, null), 3);
        this.subscriptionCheckCallback = subscriptionCheckCallback;
    }

    public final void clear() {
        onCleared();
    }

    public final void createWebView(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        this.webView = new G7.e(context);
    }

    public final void doRequestAfterInitData() {
        f fVar = new f(D.a.f13561a);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(fVar), null, new g(null), 2);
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

    public final C4184y.c getCarrierStatus() {
        return this.carrierStatus;
    }

    public final String getCipAccountType() {
        return this.cipAccountType;
    }

    public final H<String> getCipEligibleLiveResult() {
        return this.cipEligibleLiveResult;
    }

    public final Map<String, String> getCookies(boolean updateWithITunesProtocolString, String protocolString) {
        if (updateWithITunesProtocolString && protocolString != null && protocolString.length() != 0) {
            Response response = new Response();
            byte[] bytes = protocolString.getBytes(C1150b.f5517b);
            kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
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
        kotlin.jvm.internal.l.g(url, "url");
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

    public tb.c.a getRequest(String requestUrl) {
        if (requestUrl == null) {
            return null;
        }
        tb.c.a aVar = new tb.c.a();
        String str = this.url;
        if (str != null) {
            requestUrl = str;
        }
        aVar.f(requestUrl);
        aVar.e(Request.Method.GET);
        aVar.f76198j.followRedirects(false);
        return aVar;
    }

    public final int getRequestCode() {
        return this.requestCode;
    }

    public final void getStorePlatformData(String adamId, String callback) {
        kotlin.jvm.internal.l.g(adamId, "adamId");
        kotlin.jvm.internal.l.g(callback, "callback");
        C1699g.c(c0.a(this), null, null, new h(Bd.c.l(adamId), adamId, this, callback, null), 3);
    }

    public final String getSubscriptionCheckCallback() {
        return this.subscriptionCheckCallback;
    }

    public final SubscriptionStatus getSubscriptionStatus() {
        return this.subscriptionStatus;
    }

    public final ComponentCallbacksC2867o getTargetFragment() {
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
        String strG;
        Context context;
        if (bag == null) {
            return null;
        }
        new J0();
        if (this.bagKey != null) {
            G7.e eVar = this.webView;
            if (eVar != null && (context = eVar.getContext()) != null) {
                context.getApplicationContext();
            }
            String str2 = this.bagKey;
            HashMap<String, String> map = this.params;
            if (str2.equals("korAgeVerificationUrl") || str2.equals("forgottenPassword")) {
                strG = J0.g(bag.urlFromPath(new String[]{str2}), map);
            } else {
                String str3 = (String) bag.valueFromPath((Object) null, new String[]{"financeApp", "urlPath", "musicDeeplinks", str2});
                if (str3 == null) {
                    str3 = (String) bag.valueFromPath((Object) null, new String[]{"financeApp", "urlPath", "musicInternal", str2});
                }
                if (str3 == null && str2.equals("contextualUpsell")) {
                    str3 = "contextualUpsell";
                }
                strG = J0.g(bag.urlFromPath(new String[]{"financeApp", "baseUrl"}) + str3, map);
            }
            this.url = strG;
        } else {
            String str4 = this.url;
            if (str4 != null) {
                Uri uri = Uri.parse(str4);
                if (uri != null && (path = uri.getPath()) != null && A.F(path, "subscription/link", false) && (str = this.url) != null && A.F(str, "https://music.apple.com/", false)) {
                    String strUrlFromKey = bag.urlFromKey("commerceAppBaseUrl");
                    String str5 = this.url;
                    if (strUrlFromKey != null) {
                        this.url = str5 != null ? w.B(str5, "https://music.apple.com/", strUrlFromKey) : null;
                    }
                    if ("carrier".equalsIgnoreCase(uri.getQueryParameter("ch")) || uri.getQueryParameter(MVPDLinkQueryParameters.TOKEN) != null) {
                        this.cipAccountType = "cipCarrier";
                    }
                }
                this.url = J0.g(this.url, this.params);
            }
        }
        return this.url;
    }

    public final SingleLiveEventObservable<T0<?>> getUrlRequestLiveData() {
        return this.urlRequestLiveData;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final Bundle getWaitForLatestSubStatusToCloseBundle() {
        return this.waitForLatestSubStatusToCloseBundle;
    }

    public final G7.e getWebView() {
        return this.webView;
    }

    public final void initITunes(String url, StoreEventsListener listener) {
        kotlin.jvm.internal.l.g(url, "url");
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
        G7.e eVar = this.webView;
        if (eVar != null) {
            eVar.addJavascriptInterface(iTunes, "iTunes");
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
        kotlin.jvm.internal.l.g(bundle, "bundle");
        String string = bundle.getString("key_url", null);
        String string2 = bundle.getString("key_data", null);
        String string3 = bundle.getString("key_method", null);
        String string4 = bundle.getString("key_string_callback", null);
        tb.c.a aVar = new tb.c.a();
        kotlin.jvm.internal.l.d(string);
        aVar.f(string);
        if (kotlin.jvm.internal.l.c(string3, "POST")) {
            aVar.e(Request.Method.POST);
            if (string2 != null) {
                String string5 = bundle.getString("key_post_method_type", null);
                if (string5 == null || !w.E(string5, AppleHeaderName.ContentTypeApplicationJson, true)) {
                    byte[] bytes = string2.getBytes(C1150b.f5517b);
                    kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                    aVar.b(bytes);
                    if (string5 == null) {
                        string5 = "application/x-www-form-urlencoded; charset=UTF-8";
                    }
                    aVar.c("Content-Type", string5);
                } else {
                    byte[] bytes2 = string2.getBytes(C1150b.f5517b);
                    kotlin.jvm.internal.l.f(bytes2, "getBytes(...)");
                    aVar.b(bytes2);
                    aVar.c("Content-Type", string5);
                }
            }
        } else if (kotlin.jvm.internal.l.c(string3, "HEAD")) {
            aVar.e(Request.Method.Head);
        } else {
            aVar.e(Request.Method.GET);
        }
        Context applicationContext = getApplication().getApplicationContext();
        kotlin.jvm.internal.l.f(applicationContext, "getApplicationContext(...)");
        if (C4153i.v(applicationContext)) {
            aVar.c("x-android-apple-music-source", "GooglePlay");
        }
        k kVar = new k(this, bundle, string4);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(kVar), null, new l(aVar, string4, this, null), 2);
    }

    public final void mapOriginalUrlToCreateBtn(String originalUrl, Bundle createBtn) {
        kotlin.jvm.internal.l.g(originalUrl, "originalUrl");
        kotlin.jvm.internal.l.g(createBtn, "createBtn");
        this.originalUrlToCreateBtn.put(originalUrl, createBtn);
    }

    public final void mapOriginalUrlToRemoveBtn(String originalUrl, Bundle removeBtn) {
        kotlin.jvm.internal.l.g(originalUrl, "originalUrl");
        kotlin.jvm.internal.l.g(removeBtn, "removeBtn");
        this.originalUrlToRemoveBtn.put(originalUrl, removeBtn);
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        releaseWebView();
        if (this.bag != null) {
            this.bag = null;
        }
    }

    public final void onPageClosed() {
        C4184y c4184y = this.carrierHandler;
        if (c4184y != null) {
            Context context = c4184y.f51466d;
            if (context != null) {
                try {
                    context.unregisterReceiver(null);
                } catch (Exception unused) {
                }
            }
            c4184y.f51465c = null;
        }
    }

    public void populateParamsFromBundle(Bundle extras) {
        kotlin.jvm.internal.l.g(extras, "extras");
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
        kotlin.jvm.internal.l.g(js, "js");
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
        b.C0474b c0474b;
        Objects.toString(this.carrierHandler);
        C4184y c4184y = this.carrierHandler;
        if (c4184y == null || (c0474b = c4184y.f51465c) == null) {
            return;
        }
        c0474b.a(phoneNumber);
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

    public final void setCarrierStatus(C4184y.c cVar) {
        this.carrierStatus = cVar;
    }

    public final void setCipAccountType(String str) {
        this.cipAccountType = str;
    }

    public final void setCookies(HashMap<String, String> cookies) {
        kotlin.jvm.internal.l.g(cookies, "cookies");
        this.cookies = cookies;
    }

    public final void setCurrentUpButton(ITunes.JSButtons jSButtons) {
        this.currentUpButton = jSButtons;
    }

    public final void setCurrentlyLoadedUrl(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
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

    public final void setTargetFragment(ComponentCallbacksC2867o componentCallbacksC2867o) {
        this.targetFragment = componentCallbacksC2867o;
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

    public final void signOut(p308oi.a<Unit> onSignOut) {
        kotlin.jvm.internal.l.g(onSignOut, "onSignOut");
        C1699g.c(c0.a(this), null, null, new m(onSignOut, null), 3);
    }

    public final void startListeningForSMS() {
        C4184y c4184y = this.carrierHandler;
        if (c4184y != null) {
            c4184y.g();
        }
    }

    public final void updateButtonsOnPageFinished(boolean update) {
        this.updateJSButtons = update;
    }

    public final void updateITunesListener(StoreEventsListener listener) {
        ITunes iTunes = this.iTunes;
        if (iTunes != null) {
            iTunes.updateStoreEventsListener(listener);
            G7.e eVar = this.webView;
            if (eVar != null) {
                eVar.addJavascriptInterface(iTunes, "iTunes");
            }
        }
    }
}
